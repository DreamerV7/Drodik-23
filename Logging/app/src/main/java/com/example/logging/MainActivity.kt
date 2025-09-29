package com.example.logging

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        Timber.plant(Timber.DebugTree())


        findViewById<android.widget.Button>(R.id.button_log).setOnClickListener {
            val editText = findViewById<android.widget.EditText>(R.id.editText)
            val text = editText.text.toString()
            Log.v("From EditText", text)
        }


        findViewById<android.widget.Button>(R.id.button_timber).setOnClickListener {
            val editText = findViewById<android.widget.EditText>(R.id.editText)
            val text = editText.text.toString()
            Timber.v(text)
        }
    }
}