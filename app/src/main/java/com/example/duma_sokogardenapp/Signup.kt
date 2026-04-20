package com.example.duma_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.PrecomputedTextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Fetching views from the layout by id
        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val phone = findViewById<EditText>(R.id.phone)
        val password = findViewById<EditText>(R.id.password)
        val signup = findViewById<Button>(R.id.signup)

//        setting up the onclicklistener to the signup button
        signup.setOnClickListener {
//            setting up the signup api endpoint
            val api = "https://dumatimothy.alwaysdata.net/api/signup"
//            attaching  user inputs to variable params
            val params = RequestParams()
            params.put("username", username.text.toString())
            params.put("email", email.text.toString())
            params.put("phone", phone.text.toString())
            params.put("password", password.text.toString())

//            posting user inputs to database
            val helper = ApiHelper(applicationContext)
            helper.post(api, params)
        }


    }
}