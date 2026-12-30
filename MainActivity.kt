package com.example.cgoverlay

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        layout.addView(TextView(this).apply {
            text = "Overlay Demo\n\nЭто демонстрационный оверлей. Он рисует тестовые рамки и не считывает данные Chicken Gun или других приложений."
            textSize = 18f
        }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        val permission = Button(this).apply { text = "Разрешить отображение поверх окон" }
        permission.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            }
        }
        layout.addView(permission)
        val start = Button(this).apply { text = "Показать демо-рамки" }
        start.setOnClickListener {
            if (Settings.canDrawOverlays(this)) startService(Intent(this, OverlayService::class.java))
            else startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
        }
        layout.addView(start)
        val stop = Button(this).apply { text = "Скрыть оверлей" }
        stop.setOnClickListener { stopService(Intent(this, OverlayService::class.java)) }
        layout.addView(stop)
        setContentView(layout)
    }
}
