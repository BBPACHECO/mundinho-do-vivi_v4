package com.mundodedescobertas.app.routine

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mundodedescobertas.app.data.ChildPreferences

@Composable
fun RoutineList(settings: ChildPreferences, onOpen: (Routine) -> Unit) {
    val byId = remember { RoutineCatalog.routines.associateBy { it.id } }
    val visible = settings.routineOrder.filter { it != RoutineCatalog.MEDICINE || settings.medicineEnabled }
    LazyColumn(modifier = Modifier.testTag("routines_list"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(visible, key = { it }) { id ->
            val routine = byId.getValue(id)
            Card(onClick = { onOpen(routine) }, modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp).heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Picture(routine.pages.first().picture)
                    Text(routine.title, style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

@Composable
fun RoutinePlayer(routine: Routine, speak: (String) -> Unit, stop: () -> Unit, close: () -> Unit) {
    var index by rememberSaveable(routine.id) { mutableIntStateOf(0) }
    val page = routine.pages[index]
    LaunchedEffect(page) { speak(page.phrase) }
    Column(Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        LazyColumn(Modifier.weight(1f).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically)) {
            item {
                Text(if (index == 0) "Vamos começar" else "Passo $index de ${routine.pages.lastIndex}",
                    modifier = Modifier.semantics { heading() })
            }
            item { Picture(page.picture, large = true) }
            item {
                Text(page.phrase, style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
            }
        }
        OutlinedButton(onClick = { speak(page.phrase) }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
            Text("Ouvir novamente")
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { stop(); index-- }, enabled = index > 0, modifier = Modifier.weight(1f).heightIn(min = 48.dp)) {
                Text("Passo anterior")
            }
            Button(onClick = { stop(); if (index == routine.pages.lastIndex) close() else index++ },
                modifier = Modifier.weight(1f).heightIn(min = 48.dp)) {
                Text(if (index == routine.pages.lastIndex) "Terminar" else "Avançar")
            }
        }
        TextButton(onClick = { stop(); close() }, modifier = Modifier.heightIn(min = 48.dp)) { Text("Pular rotina") }
    }
}

@Composable
fun FeelingsScreen(speak: (String) -> Unit) {
    LazyVerticalGrid(modifier = Modifier.testTag("feelings_grid"), columns = GridCells.Adaptive(148.dp), contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(RoutineCatalog.feelings, key = { it.phrase }) { feeling ->
            Card(onClick = { speak(feeling.phrase) }, modifier = Modifier.fillMaxWidth().heightIn(min = 132.dp)) {
                Column(Modifier.fillMaxWidth().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (feeling.pain != null) PainPicture(feeling.pain) else Picture(feeling.picture)
                    Text(feeling.phrase, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
private fun Picture(symbol: String, large: Boolean = false) {
    Text(symbol, fontSize = if (large) 80.sp else 40.sp, modifier = Modifier.clearAndSetSemantics {})
}

@Composable
private fun PainPicture(region: PainRegion) {
    val body = MaterialTheme.colorScheme.onSurfaceVariant
    val marker = Color(0xFFB3261E)
    Canvas(Modifier.size(width = 76.dp, height = 67.dp).clearAndSetSemantics {}) {
        fun point(x: Float, y: Float) = Offset(size.width * x, size.height * y)
        val width = 5.dp.toPx()
        fun limb(x: Float, y: Float, toX: Float, toY: Float) =
            drawLine(body, point(x, y), point(toX, toY), width, StrokeCap.Round)

        drawCircle(body, size.height * .14f, point(.5f, .19f), style = Stroke(2.dp.toPx()))
        drawCircle(body, 1.1.dp.toPx(), point(.46f, .17f))
        drawCircle(body, 1.1.dp.toPx(), point(.54f, .17f))
        drawLine(body, point(.47f, .24f), point(.53f, .24f), 1.4.dp.toPx(), StrokeCap.Round)
        limb(.5f, .34f, .5f, .67f)
        limb(.5f, .43f, .25f, .59f)
        limb(.5f, .43f, .75f, .59f)
        limb(.5f, .65f, .36f, .92f)
        limb(.5f, .65f, .64f, .92f)
        val (center, radius) = when (region) {
            PainRegion.GENERAL -> point(.5f, .49f) to .46f
            PainRegion.HEAD -> point(.5f, .11f) to .11f
            PainRegion.BELLY -> point(.5f, .61f) to .105f
            PainRegion.TOOTH -> point(.5f, .25f) to .06f
            PainRegion.THROAT -> point(.5f, .36f) to .065f
            PainRegion.EAR -> point(.63f, .19f) to .06f
            PainRegion.ARM -> point(.7f, .55f) to .08f
            PainRegion.LEG -> point(.6f, .83f) to .08f
        }
        fun highlight(at: Offset) {
            drawCircle(marker.copy(alpha = .24f), size.height * radius, at)
            drawCircle(marker, size.height * radius, at, style = Stroke(2.dp.toPx()))
        }
        highlight(center)
        if (region in listOf(PainRegion.EAR, PainRegion.ARM, PainRegion.LEG)) {
            highlight(Offset(size.width - center.x, center.y))
        }
    }
}

@Composable
fun ManageRoutines(settings: ChildPreferences, update: ((ChildPreferences) -> ChildPreferences) -> Unit) {
    val byId = remember { RoutineCatalog.routines.associateBy { it.id } }
    LazyColumn(modifier = Modifier.testTag("manage_routines_list"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("A ordem abaixo aparece em Minha Rotina. A rotina de remédio só aparece quando ativada por um responsável.")
        }
        items(settings.routineOrder, key = { it }) { id ->
            val index = settings.routineOrder.indexOf(id)
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text(byId.getValue(id).title, style = MaterialTheme.typography.titleMedium)
                    if (id == RoutineCatalog.MEDICINE) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Mostrar rotina de remédio", Modifier.weight(1f))
                            Switch(settings.medicineEnabled, { enabled -> update { it.copy(medicineEnabled = enabled) } },
                                Modifier.semantics { contentDescription = "Mostrar rotina de remédio" })
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextButton(enabled = index > 0,
                            onClick = { update { it.copy(routineOrder = RoutineCatalog.move(it.routineOrder, id, -1)) } },
                            modifier = Modifier.heightIn(min = 48.dp).semantics { contentDescription = "Subir ${byId.getValue(id).title}" }) { Text("Subir") }
                        TextButton(enabled = index < settings.routineOrder.lastIndex,
                            onClick = { update { it.copy(routineOrder = RoutineCatalog.move(it.routineOrder, id, 1)) } },
                            modifier = Modifier.heightIn(min = 48.dp).semantics { contentDescription = "Descer ${byId.getValue(id).title}" }) { Text("Descer") }
                    }
                }
            }
        }
    }
}
