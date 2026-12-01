package com.example.android8

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android8.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEj1.setOnClickListener { startActivity(Intent(this, Ej1Activity::class.java)) }
        binding.btnEj2.setOnClickListener { startActivity(Intent(this, Ej2Activity::class.java)) }
        binding.btnEj3.setOnClickListener { startActivity(Intent(this, Ej3Activity::class.java)) }
        binding.btnEj4.setOnClickListener { startActivity(Intent(this, Ej4Activity::class.java)) }
        binding.btnEj5.setOnClickListener { startActivity(Intent(this, Ej5Activity::class.java)) }
        binding.btnEj6.setOnClickListener { startActivity(Intent(this, Ej6Activity::class.java)) }
        binding.btnEj7.setOnClickListener { startActivity(Intent(this, Ej7Activity::class.java)) }
        binding.btnEj8.setOnClickListener { startActivity(Intent(this, Ej8Activity::class.java)) }
    }
}
