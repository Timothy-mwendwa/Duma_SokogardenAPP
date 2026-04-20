package com.example.duma_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Retrieving information about the product passed using the intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)

//        Fetching the textviews for the name and cost
        val txtname = findViewById<TextView>(R.id.txtproductname)
        val txtcost = findViewById<TextView>(R.id.txtproductcost)

//        updating the textviews with the retrieved data
        txtname.text = name
        txtcost.text = "Ksh $cost"

//        fetching the edittext and button
        val btnpay = findViewById<Button>(R.id.pay)
        val phone = findViewById<EditText>(R.id.phone)

//        setting onclicklistener for the button
        btnpay.setOnClickListener {
//            setting api endpoint
            val api = "http://dumatimothy.alwaysdata.net/api/mpesa_payment"
//            attaching user inputs to params variable
            val params = RequestParams()
            params.put("amount", cost)
            params.put("phone", phone.text.toString())

//            posting data to database
            val helper = ApiHelper(applicationContext)
            helper.post(api, params)
        }

    }
}