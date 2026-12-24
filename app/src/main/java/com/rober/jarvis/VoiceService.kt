package com.rober.jarvis

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer

class VoiceService : Service() {
    private var recognizer: SpeechRecognizer? = null
    private val handler = Handler(Looper.getMainLooper())

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        iniciar()
        return START_STICKY
    }

    private fun iniciar() {
        if (recognizer == null) {
            recognizer = SpeechRecognizer.createSpeechRecognizer(this)
            recognizer?.setRecognitionListener(object : RecognitionListener {
                override fun onResults(results: Bundle?) {
                    val textos = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    val texto = textos?.firstOrNull()?.lowercase() ?: ""
                    ejecutar(texto)
                    reiniciar()
                }
                override fun onError(error: Int) { reiniciar() }
                override fun onReadyForSpeech(params: Bundle?) {}
                override fun onBeginningOfSpeech() {}
                override fun onRmsChanged(rmsdB: Float) {}
                override fun onBufferReceived(buffer: ByteArray?) {}
                override fun onEndOfSpeech() {}
                override fun onPartialResults(partialResults: Bundle?) {}
                override fun onEvent(eventType: Int, params: Bundle?) {}
            })
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-PE")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
        }
        try { recognizer?.startListening(intent) } catch (e: Exception) { reiniciar() }
    }

    private fun reiniciar() {
        handler.postDelayed({ iniciar() }, 600)
    }

    private fun ejecutar(texto: String) {
        if (!texto.contains("jarvis")) return
        val servicio = JarvisAccessibilityService.instance ?: return
        when {
            texto.contains("cambia") || texto.contains("siguiente") -> servicio.cambiarVideo()
            texto.contains("anterior") -> servicio.videoAnterior()
            texto.contains("pausa") || texto.contains("contin") || texto.contains("play") -> servicio.pausarOContinuar()
            texto.contains("regresa") || texto.contains("atr") -> servicio.regresar()
        }
    }

    override fun onDestroy() {
        recognizer?.destroy()
        super.onDestroy()
    }}
