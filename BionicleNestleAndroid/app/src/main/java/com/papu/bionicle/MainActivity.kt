package com.papu.bionicle

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var root: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        hideSystemUi()

        root = FrameLayout(this)
        val bg = ImageView(this).apply {
            setImageDrawable(android.graphics.drawable.Drawable.createFromStream(assets.open("title_screen.png"), null))
            scaleType = ImageView.ScaleType.FIT_XY
            contentDescription = "Menú de inicio BIONICLE Nestlé 2001"
        }
        root.addView(bg, FrameLayout.LayoutParams(-1, -1))

        // Tap regions follow the three illustrated stone buttons in the landscape artwork.
        root.setOnTouchListener { _, event ->
            if (event.action == android.view.MotionEvent.ACTION_UP) {
                val x = event.x / root.width
                val y = event.y / root.height
                if (y in 0.78f..0.98f) {
                    when {
                        x < 0.35f -> startGamePreview()
                        x < 0.66f -> showOptions()
                        else -> showExitConfirm()
                    }
                    true
                } else false
            } else true
        }
        setContentView(root)
    }

    private fun startGamePreview() {
        AlertDialog.Builder(this)
            .setTitle("BIONICLE · 2001")
            .setMessage("¡Menú listo! El siguiente paso es montar el nivel de plataformas y conectar los recursos originales del juego.")
            .setPositiveButton("Continuar", null)
            .show()
    }

    private fun showOptions() {
        AlertDialog.Builder(this)
            .setTitle("Opciones")
            .setItems(arrayOf("Pantalla horizontal: activada", "Audio: pendiente de integrar", "Volver al menú")) { dialog, _ -> dialog.dismiss() }
            .show()
    }

    private fun showExitConfirm() {
        AlertDialog.Builder(this)
            .setTitle("Salir")
            .setMessage("¿Quieres cerrar el menú?")
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Salir") { _, _ -> finish() }
            .show()
    }

    private fun hideSystemUi() {
        window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE)
    }
}
