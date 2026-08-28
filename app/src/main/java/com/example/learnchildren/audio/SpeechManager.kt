package com.example.learnchildren.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import java.util.Locale
import kotlin.concurrent.thread
import kotlin.math.sin

class SpeechManager(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var isInitialized = false
    private var lastChimeTime = 0L

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isInitialized = true
            tts?.setSpeechRate(0.9f)
            tts?.setPitch(1.25f)
        }
    }

    fun speakTr(text: String) {
        if (!isInitialized || tts == null) return
        val trLocale = Locale.forLanguageTag("tr-TR")
        tts?.language = trLocale
        tts?.setPitch(1.28f)
        tts?.setSpeechRate(0.9f)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "tr_utterance_${System.currentTimeMillis()}")
    }

    fun speakEn(text: String) {
        if (!isInitialized || tts == null) return
        val enLocale = Locale.US
        tts?.language = enLocale
        tts?.setPitch(1.2f)
        tts?.setSpeechRate(0.88f)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "en_utterance_${System.currentTimeMillis()}")
    }

    fun playSuccessChime() {
        val now = System.currentTimeMillis()
        if (now - lastChimeTime < 2500) return
        lastChimeTime = now

        thread(name = "SuccessChimeThread") {
            try {
                val sampleRate = 44100
                val notes = doubleArrayOf(523.25, 659.25, 783.99, 1046.50) // C5, E5, G5, C6
                val noteDuration = 0.12 // seconds per note
                val numSamplesPerNote = (sampleRate * noteDuration).toInt()
                val totalSamples = numSamplesPerNote * notes.size
                val buffer = ShortArray(totalSamples)

                var offset = 0
                for (freq in notes) {
                    for (i in 0 until numSamplesPerNote) {
                        val t = i.toDouble() / sampleRate
                        val envelope = (1.0 - (i.toDouble() / numSamplesPerNote)).coerceIn(0.0, 1.0)
                        val angle = 2.0 * Math.PI * freq * t
                        val sample = (sin(angle) * Short.MAX_VALUE * 0.4 * envelope).toInt().toShort()
                        buffer[offset + i] = sample
                    }
                    offset += numSamplesPerNote
                }

                val audioAttributes = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()

                val audioFormat = AudioFormat.Builder()
                    .setSampleRate(sampleRate)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()

                val audioTrack = AudioTrack(
                    audioAttributes,
                    audioFormat,
                    buffer.size * 2,
                    AudioTrack.MODE_STATIC,
                    0
                )

                audioTrack.write(buffer, 0, buffer.size)
                audioTrack.play()
                Thread.sleep((notes.size * noteDuration * 1000).toLong() + 100)
                audioTrack.release()
            } catch (e: Exception) {
                // Ignore audio errors gracefully
            }
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
