package com.example.parcialunoexam

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.parcialunoexam.databinding.ActivityDetallesBinding

class DetallesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetallesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetallesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra("nombre")
        val noControl = intent.getStringExtra("noControl")

        binding.txtNombreDetalle.text = "Nombre: $nombre"
        binding.txtNoControlDetalle.text = "No. Control: $noControl"

        binding.btnRegresar.setOnClickListener {
            finish() // Regresa a MainActivity
        }
    }
}
