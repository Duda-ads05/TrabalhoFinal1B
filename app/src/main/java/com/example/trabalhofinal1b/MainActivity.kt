package com.example.trabalhofinal1b

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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
        findViewById<TextView>(R.id.TxtTitulo)
        findViewById<TextView>(R.id.TxtMangabeiras)
        val btnCuriosidade1 = findViewById<Button>(R.id.btnCuriosidade1)
        val btnCuriosidade2 = findViewById<Button>(R.id.btnCuriosidade2)
        val btnCuriosidade3 = findViewById<Button>(R.id.btnCuriosidade3)
        val btnCuriosidade4 = findViewById<Button>(R.id.btnCuriosidade4)
        val btnInf = findViewById<Button>(R.id.btnInf)

        btnCuriosidade1.setOnClickListener{
            startActivity(Intent(this,Curiosidade1Activity::class.java))
        }
        btnCuriosidade2.setOnClickListener{
            startActivity(Intent(this, Curiosidade2Activity::class.java))
        }
        btnCuriosidade3.setOnClickListener{
            startActivity(Intent(this, Curiosidade3Activity::class.java))
        }
        btnCuriosidade4.setOnClickListener {
            startActivity(Intent(this, Curiosidade4Activity::class.java ))
        }
        btnInf.setOnClickListener{
            startActivity(Intent(this, InformacoesActivity::class.java))
        }

    }
}