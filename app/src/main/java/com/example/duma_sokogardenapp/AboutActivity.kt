package com.example.duma_sokogardenapp

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutActivity : AppCompatActivity() {

    //        Declaring a tts variable
    lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetching views by id
        val textview = findViewById<TextView>(R.id.textView)
        val btnSpeak = findViewById<Button>(R.id.btnspeak)

//        creating a tts object
        tts = TextToSpeech(this) {
//            Checking if tts is available
            if (it == TextToSpeech.SUCCESS) {
//                Assigning tts a language
                tts.language = Locale.UK
            }
        }
//        setting onclicklistener
        btnSpeak.setOnClickListener {
//            accessing the text
            val text = textview.text.toString()
//            Giving tts variable text to speak
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }
//    function to stop the tts from speaking when we leave the app/activity
    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}