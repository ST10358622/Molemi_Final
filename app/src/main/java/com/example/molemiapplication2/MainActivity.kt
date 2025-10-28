package com.example.molemiapplication2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var btnFarmer: MaterialButton
    private lateinit var btnBuyer: MaterialButton
    private lateinit var btnAdmin: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnFarmer = findViewById(R.id.btnFarmer)
        btnBuyer = findViewById(R.id.btnBuyer)
        btnAdmin = findViewById(R.id.btnAdmin)

        btnFarmer.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("role", "farmer")
            startActivity(intent)
        }

        btnBuyer.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("role", "buyer")
            startActivity(intent)
        }

        btnAdmin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("role", "admin")
            startActivity(intent)
        }
    }
}
