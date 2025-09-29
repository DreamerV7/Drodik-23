package com.example.attributes

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : Activity() {

    private lateinit var editText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        editText = findViewById(R.id.editText)


        findViewById<Button>(R.id.buttonBlackText).setOnClickListener {
            editText.setTextColor(Color.BLACK)
        }

        findViewById<Button>(R.id.buttonRedText).setOnClickListener {
            editText.setTextColor(Color.RED)
        }


        findViewById<Button>(R.id.buttonSmallText).setOnClickListener {
            editText.textSize = 8f // 8sp
        }

        findViewById<Button>(R.id.buttonLargeText).setOnClickListener {
            editText.textSize = 24f // 24sp
        }


        findViewById<Button>(R.id.buttonWhiteBackground).setOnClickListener {
            editText.setBackgroundColor(Color.WHITE)
        }

        findViewById<Button>(R.id.buttonYellowBackground).setOnClickListener {
            editText.setBackgroundColor(Color.YELLOW)
        }
    }
}