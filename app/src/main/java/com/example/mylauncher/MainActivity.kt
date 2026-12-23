package com.example.mylauncher

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import org.json.JSONObject
import java.net.URL
import kotlin.concurrent.thread

class MainActivity : Activity() {
    private val manifestUrl =
        "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val output = TextView(this).apply { textSize = 18f }
        val button = Button(this).apply { text = "معلومات إصدار 26.3" }

        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
            addView(button)
            addView(output)
        })

        button.setOnClickListener {
            button.isEnabled = false
            output.text = "جارٍ التحميل..."
            thread {
                val result = try {
                    load("26.3")
                } catch (e: Exception) {
                    "خطأ: ${e.message}"
                }
                runOnUiThread {
                    output.text = result
                    button.isEnabled = true
                }
            }
        }
    }

    private fun json(url: String) = JSONObject(URL(url).readText())

    private fun load(id: String): String {
        val versions = json(manifestUrl).getJSONArray("versions")
        for (i in 0 until versions.length()) {
            val v = versions.getJSONObject(i)
            if (v.getString("id") != id) continue
            val info = json(v.getString("url"))
            return "Java: " + info.getJSONObject("javaVersion").getInt("majorVersion") +
                "\nMain class: " + info.getString("mainClass") +
                "\nLibraries: " + info.getJSONArray("libraries").length()
        }
        return "الإصدار غير موجود"
    }
}
