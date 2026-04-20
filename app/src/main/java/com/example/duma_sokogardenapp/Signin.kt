package com.example.duma_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        fetching the views from the layout using the id
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signin = findViewById<Button>(R.id.signin)

//        Setting the Onclicklistener to the signin button
        signin.setOnClickListener {
//            api endpoint to handle signin
            val api = "http://dumatimothy.alwaysdata.net/api/signin"

//            adding user inputs to a variable
            val params = RequestParams()
            params.put("email", email.text.toString())
            params.put("password", password.text.toString())
//            accessing the api helper and posting user inputs to database
            val helper = ApiHelper(applicationContext)
            helper.post_login(api, params)
        }

    }
}