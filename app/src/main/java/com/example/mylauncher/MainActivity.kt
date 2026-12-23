package com.example.mylauncher

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
            setBackgroundColor(Color.rgb(24, 32, 24))
        }

        fun label(value: String, size: Float) = TextView(this).apply {
            text = value
            textSize = size
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(0, 24, 0, 24)
        }

        fun button(value: String, message: String) = Button(this).apply {
            text = value
            setOnClickListener {
                Toast.makeText(this@MainActivity, message, Toast.LENGTH_LONG).show()
            }
        }

        page.addView(label("WLauncher", 36f))
        page.addView(label("اختر الإصدار", 18f))
        page.addView(Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("26.3", "26.2", "26.1")
            )
            setBackgroundColor(Color.LTGRAY)
        })
        page.addView(button("تسجيل الدخول بـ Microsoft", "قيد التطوير"))
        page.addView(button("▶ لعب", "تشغيل اللعبة قيد التطوير"))

        setContentView(page)
    }
}
