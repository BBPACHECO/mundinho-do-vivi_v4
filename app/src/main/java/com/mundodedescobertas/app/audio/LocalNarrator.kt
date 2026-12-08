package com.mundodedescobertas.app.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import com.mundodedescobertas.app.data.ChildPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.IOException
import java.security.MessageDigest
import java.util.Locale

const val NARRATION_SAMPLE = "Oi! Vamos descobrir coisas novas. Esta é a letra Bê, de bola. Esta é a letra Quê, de queijo. Zero, um, dois, três, dezesseis e trinta."
data class NarrationOption(val id: String, val label: String)

/** Reproduz clipes locais e usa somente vozes instaladas que dispensam rede. */
class LocalNarrator(context: Context) {
    private val assets = context.applicationContext.assets
    private val clips = runCatching { assets.list("narration")?.toSet().orEmpty() }.getOrDefault(emptySet())
    private val bundled = NarrationOption("", "Voz feminina pt-BR incorporada (sintética)")
    private val _options = MutableStateFlow(if (clips.any { it.endsWith(".mp3") }) listOf(bundled) else emptyList())
    val options = _options.asStateFlow()
    private val main = Handler(Looper.getMainLooper())
    private var closed = false
    private var player: MediaPlayer? = null
    private var installed = emptyList<Voice>()
    private var tts: TextToSpeech? = null

    init {
        tts = runCatching {
            TextToSpeech(context.applicationContext) { status ->
                main.post {
                    if (!closed && status == TextToSpeech.SUCCESS) loadVoices()
                }
            }
        }.getOrNull()
    }

    private fun loadVoices() {
        installed = runCatching { tts?.voices.orEmpty() }.getOrDefault(emptySet())
            .filter { it.locale.language == "pt" && !it.isNetworkConnectionRequired && "notInstalled" !in it.features.orEmpty() }
            .sortedWith(compareByDescending<Voice> { it.locale.country == "BR" }.thenByDescending { it.quality }.thenBy { it.name })
        _options.value = _options.value + installed.mapIndexed { index, voice ->
            val locale = voice.locale.toLanguageTag()
            NarrationOption(voice.name, "Voz do aparelho $locale (${index + 1})")
        }
    }

    fun speak(text: String, settings: ChildPreferences) {
        stop()
        val volume = settings.effectiveNarrationVolume
        if (closed || !settings.narrationEnabled || volume <= 0f) return
        val preferred = installed.firstOrNull { it.name == settings.narrationVoice }
        if (preferred == null && playClip(text, volume)) return
        val engine = tts ?: return
        val params = Bundle().apply { putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, volume) }
        val spoken = (listOfNotNull(preferred) + installed).distinct().any { voice ->
            runCatching {
                engine.setVoice(voice) == TextToSpeech.SUCCESS &&
                    engine.speak(text, TextToSpeech.QUEUE_FLUSH, params, "vivi-narration") == TextToSpeech.SUCCESS
            }.getOrDefault(false)
        }
        if (!spoken && preferred != null) playClip(text, volume)
    }

    private fun playClip(text: String, volume: Float): Boolean {
        val filename = clipName(text)
        if (filename !in clips) return false
        val next = MediaPlayer()
        return try {
            assets.openFd("narration/$filename").use { next.setDataSource(it.fileDescriptor, it.startOffset, it.length) }
            next.setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build())
            next.setVolume(volume, volume)
            next.setOnCompletionListener { if (player === next) releasePlayer() }
            next.setOnErrorListener { _, _, _ -> if (player === next) releasePlayer(); true }
            next.setOnPreparedListener { if (player === next) next.start() }
            player = next
            next.prepareAsync()
            true
        } catch (_: IOException) {
            next.release()
            player = null
            false
        } catch (_: RuntimeException) {
            next.release()
            player = null
            false
        }
    }

    private fun releasePlayer() {
        val previous = player
        player = null
        previous?.release()
    }

    fun stop() {
        releasePlayer()
        runCatching { tts?.stop() }
    }

    fun close() {
        closed = true
        stop()
        runCatching { tts?.shutdown() }
        tts = null
    }

    companion object {
        fun clipName(text: String): String {
            val digest = MessageDigest.getInstance("SHA-256").digest(text.toByteArray(Charsets.UTF_8))
            return digest.joinToString("") { String.format(Locale.ROOT, "%02x", it.toInt() and 0xff) } + ".mp3"
        }
    }
}
