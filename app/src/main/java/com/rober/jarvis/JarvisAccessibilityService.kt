package com.rober.jarvis

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

class JarvisAccessibilityService : AccessibilityService() {
    companion object { var instance: JarvisAccessibilityService? = null }

    override fun onServiceConnected() { instance = this }
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}
    override fun onDestroy() { instance = null; super.onDestroy() }

    fun regresar() { performGlobalAction(GLOBAL_ACTION_BACK) }
    fun cambiarVideo() { deslizar(0.75f, 0.25f) }
    fun videoAnterior() { deslizar(0.25f, 0.75f) }

    fun pausarOContinuar() {
        val ancho = resources.displayMetrics.widthPixels.toFloat()
        val alto = resources.displayMetrics.heightPixels.toFloat()
        val path = Path().apply { moveTo(ancho / 2, alto / 2) }
        val gesto = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 80)).build()
        dispatchGesture(gesto, null, null)
    }

    private fun deslizar(inicioY: Float, finY: Float) {
        val ancho = resources.displayMetrics.widthPixels.toFloat()
        val alto = resources.displayMetrics.heightPixels.toFloat()
        val path = Path().apply {
            moveTo(ancho / 2, alto * inicioY)
            lineTo(ancho / 2, alto * finY)
        }
        val gesto = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 250)).build()
        dispatchGesture(gesto, null, null)
    }}
