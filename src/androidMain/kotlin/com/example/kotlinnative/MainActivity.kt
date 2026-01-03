package com.example.kotlinnative

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this).apply {
            text = Greeting().greet() + "\nTarget: Android"
            textSize = 24f
            gravity = android.view.Gravity.CENTER
        }
        setContentView(textView)
    }
}
