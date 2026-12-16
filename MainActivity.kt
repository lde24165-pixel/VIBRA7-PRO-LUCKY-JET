package com.vibra7.proscanner

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.widget.*
import android.graphics.Color

class MainActivity : Activity() {
    private val requestCapture = 701
    private lateinit var status: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            setBackgroundColor(Color.rgb(7,20,38))
        }
        fun label(text: String, size: Float, color: Int = Color.WHITE) =
            TextView(this).apply { this.text=text; textSize=size; setTextColor(color); setPadding(0,12,0,12) }
        layout.addView(label("VIBRA7 PRO", 27f, Color.rgb(100,185,255)))
        layout.addView(label("AUTO SCANNER · LIVE", 15f, Color.LTGRAY))
        layout.addView(label("Lecture OCR des résultats visibles à l’écran. Le scanner ne prédit pas les manches futures.", 14f, Color.LTGRAY))
        status = label("État : arrêté", 17f)
        layout.addView(status)
        val start = Button(this).apply {
            text = "AUTORISER LE SCANNER"
            setOnClickListener {
                val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
                startActivityForResult(manager.createScreenCaptureIntent(), requestCapture)
            }
        }
        layout.addView(start)
        val stop = Button(this).apply {
            text = "ARRÊTER LE SCANNER"
            setOnClickListener {
                stopService(Intent(this@MainActivity, CaptureService::class.java))
                status.text = "État : arrêté"
            }
        }
        layout.addView(stop)
        layout.addView(label("Comment utiliser : ouvre 1win, démarre le scanner et accepte la capture Android. Les textes reconnus apparaîtront dans les notifications/journaux de l’application dans une prochaine version.", 13f, Color.LTGRAY))
        setContentView(layout)
    }
    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == requestCapture && resultCode == RESULT_OK && data != null) {
            val service = Intent(this, CaptureService::class.java).apply {
                putExtra("resultCode", resultCode)
                putExtra("captureData", data)
            }
            startForegroundService(service)
            status.text = "État : autorisation accordée"
        } else if (requestCode == requestCapture) status.text = "État : autorisation refusée"
    }
}
