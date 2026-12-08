package com.mundodedescobertas.app.integration

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.mundodedescobertas.app.MainActivity
import com.mundodedescobertas.app.ViviApplication
import com.mundodedescobertas.app.audio.LocalNarrator
import com.mundodedescobertas.app.audio.NARRATION_SAMPLE
import com.mundodedescobertas.app.learning.LearningCatalog
import com.mundodedescobertas.app.routine.RoutineCatalog
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowMediaPlayer

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = ViviApplication::class, qualifiers = "w393dp-h852dp-port")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class RoutineRuntimeTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Before fun resetRoutinePreferences() {
        val app = compose.activity.application as ViviApplication
        runBlocking {
            app.preferences.update {
                it.copy(medicineEnabled = false, routineOrder = RoutineCatalog.normalizeOrder(emptyList()))
            }
        }
    }

    @Test fun routineSupportsReplayPreviousSkipAndBothBackActions() {
        val players = mutableListOf<ShadowMediaPlayer>()
        compose.runOnIdle {
            ShadowMediaPlayer.setMediaInfoProvider { ShadowMediaPlayer.MediaInfo(60_000, 0) }
            ShadowMediaPlayer.setCreateListener { _, shadow -> players.add(shadow) }
        }
        open("Minha Rotina")
        compose.onNodeWithText("Hora do remédio").assertDoesNotExist()
        compose.onNodeWithTag("routines_list").performScrollToNode(hasText("Hora de dormir"))
        compose.onNodeWithTag("routines_list").performScrollToIndex(0)
        compose.onNodeWithText("Hora de acordar").performClick()
        compose.onNodeWithText("Bom dia! Vamos acordar devagar.").assertIsDisplayed()
        compose.runOnIdle { assertEquals(ShadowMediaPlayer.State.STARTED, players.single().state) }
        compose.onNodeWithText("Ouvir novamente").performClick()
        compose.runOnIdle {
            assertEquals(ShadowMediaPlayer.State.END, players.first().state)
            assertEquals(ShadowMediaPlayer.State.STARTED, players.last().state)
        }
        compose.onNodeWithText("Avançar").performClick()
        compose.onNodeWithText("Sente-se na cama.").assertIsDisplayed()
        compose.onNodeWithText("Passo anterior").performClick()
        compose.onNodeWithText("Bom dia! Vamos acordar devagar.").assertIsDisplayed()
        compose.onNodeWithText("Pular rotina").performClick()
        compose.onNodeWithTag("routines_list").assertIsDisplayed()
        compose.runOnIdle { assertTrue(players.all { it.state == ShadowMediaPlayer.State.END }) }
        compose.onNodeWithText("Hora de acordar").performClick()
        compose.onNodeWithText("Avançar").performClick()
        compose.runOnIdle { compose.activity.onBackPressedDispatcher.onBackPressed() }
        compose.onNodeWithTag("routines_list").assertIsDisplayed()
        compose.runOnIdle { assertTrue(players.all { it.state == ShadowMediaPlayer.State.END }) }
        compose.onNodeWithText("Voltar").performClick()
        compose.onNodeWithTag("home_areas").assertExists()
    }

    @Test fun adultGateControlsMedicineAndOrder() {
        waitForHome()
        compose.onNodeWithText("Responsáveis").performClick()
        compose.onNodeWithText("Um momento com o responsável").assertIsDisplayed()
        val challenge = compose.onNodeWithTag("adult_challenge").fetchSemanticsNode()
            .config[androidx.compose.ui.semantics.SemanticsProperties.Text].joinToString(" ") { it.text }
        val operands = Regex("[0-9]+").findAll(challenge).map { it.value.toInt() }.toList()
        compose.onNodeWithTag("adult_answer").performTextInput((operands[0] * operands[1]).toString())
        compose.onNodeWithText("Entrar nas configurações").performClick()
        compose.onNodeWithText("Organizar Minha Rotina").performScrollTo().performClick()
        compose.onNodeWithTag("manage_routines_list").performScrollToNode(hasText("Hora do remédio"))
        compose.onNodeWithContentDescription("Mostrar rotina de remédio").assertIsOff().performClick()
        compose.waitUntil(10_000) {
            compose.onAllNodes(hasContentDescription("Mostrar rotina de remédio") and isOn()).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithContentDescription("Subir Hora do remédio").performClick()
        compose.onNodeWithText("Voltar").performClick()
        compose.onNodeWithText("Voltar").performClick()
        open("Minha Rotina")
        compose.onNodeWithTag("routines_list").performScrollToNode(hasText("Hora do remédio"))
        compose.onNodeWithText("Hora do remédio").performClick()
        compose.onNodeWithText("Nesta rotina, um adulto cuida de você.").assertIsDisplayed()
    }

    @Test fun feelingsAndLearningHaveBundledOfflineClips() {
        open("Como estou hoje")
        compose.onNodeWithText("Estou feliz").performClick()
        compose.onNodeWithTag("feelings_grid").performScrollToNode(hasText("Minha perna dói"))
        compose.onNodeWithText("Minha perna dói").performClick()
        compose.onNodeWithText("Voltar").performClick()
        compose.onNodeWithTag("home_areas").assertExists()

        assertEquals(11, RoutineCatalog.routines.size)
        assertEquals(24, RoutineCatalog.feelings.map { it.phrase }.distinct().size)
        val phrases = RoutineCatalog.routines.flatMap { routine -> routine.pages.map { it.phrase } } +
            RoutineCatalog.feelings.map { it.phrase } + LearningCatalog.letterNames.values +
            LearningCatalog.numberNames + LearningCatalog.numberNames.map { "Esse é o número ${it}." } +
            LearningCatalog.words.map { it.narration } + NARRATION_SAMPLE
        val assets = compose.activity.assets
        phrases.distinct().forEach { phrase ->
            assets.openFd("narration/${LocalNarrator.clipName(phrase)}").use {
                assertTrue("Clipe vazio: $phrase", it.length > 0)
            }
        }
    }

    private fun waitForHome() {
        compose.waitUntil(30_000) {
            compose.onAllNodesWithTag("home_areas").fetchSemanticsNodes().isNotEmpty()
        }
    }

    private fun open(title: String) {
        waitForHome()
        compose.onNodeWithTag("home_areas").performScrollToNode(hasText(title))
        compose.onNodeWithText(title).performClick()
    }
}
