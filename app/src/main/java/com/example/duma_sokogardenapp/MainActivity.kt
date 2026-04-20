package com.example.duma_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val signUp = findViewById<Button>(R.id.signup)
        signUp.setOnClickListener {
            val intent = Intent(applicationContext, Signup::class.java)
            startActivity(intent)
        }

        val signIn = findViewById<Button>(R.id.signin)
        signIn.setOnClickListener {
            val intent = Intent(applicationContext, Signin::class.java)
            startActivity(intent)
        }

        val aboutbtn = findViewById<Button>(R.id.about)
        aboutbtn.setOnClickListener {
            val  intent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }

        val speechText = findViewById<Button>(R.id.speechtext)
        speechText.setOnClickListener {
            val  intent = Intent(applicationContext, SpeechToTextActivity::class.java)
            startActivity(intent)
        }

//        fetch the recyclerview and progress bar using their id
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)

//        setting the api endpoint
        val api = "http://dumatimothy.alwaysdata.net/api/get_product_details"

//        fetching the products using the api helper
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerview, progressbar)
    }
}







