package com.example.santaluziamg

import android.content.Intent
import android.net.Uri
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
    val  tvTela = findViewById<TextView>(R.id.tvTela)
    val btnHistoria = findViewById<Button>(R.id.btnHistoria)
    val btnTurismo = findViewById<Button>(R.id.btnTurismo)
    val btnCultura = findViewById<Button>(R.id.btnCultura)
    val btnGeografia = findViewById<Button>(R.id.btnGeografia)
    val btnLigarPrefeitura = findViewById<Button>(R.id.btnLigarPrefeitura)
    val btnAbrirSite = findViewById<Button>(R.id.btnAbrirSite)

        btnHistoria.setOnClickListener { view ->
          val intentTelaHistoria = Intent(this, TelaHistoria::class.java)
          startActivity(intentTelaHistoria)
        }

        btnTurismo.setOnClickListener { view ->
            val intentTelaTurismo = Intent (this, TelaTurismo::class.java)
            startActivity(intentTelaTurismo)
        }

        btnCultura.setOnClickListener { view ->
            val intentTelaCultura = Intent (this, TelaCultura::class.java)
            startActivity(intentTelaCultura)
        }

        btnGeografia.setOnClickListener { view ->
            val intentTelaGeografia = Intent (this, TelaGeografia::class.java)
            startActivity(intentTelaGeografia)
        }

        btnLigarPrefeitura.setOnClickListener { view ->
            val uritelefone = Uri.parse("tel:313641-5253")
            val intentligar = Intent(Intent.ACTION_DIAL, uritelefone)
            startActivity(intentligar)
        }

        btnAbrirSite.setOnClickListener { view ->
            val urisite = Uri.parse("https://santaluzia.pb.gov.br/")
            val intentAbriSite = Intent(Intent.ACTION_VIEW, urisite)
            startActivity(intentAbriSite)
        }
    }
}