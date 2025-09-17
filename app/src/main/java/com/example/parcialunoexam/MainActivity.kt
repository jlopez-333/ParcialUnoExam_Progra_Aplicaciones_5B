package com.example.parcialunoexam

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.parcialunoexam.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val listaAgenda = ArrayList<Agenda>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Botón Agregar
        binding.btnAgregar.setOnClickListener {
            val nombre = binding.txtNombre.text.toString().trim()
            val noControl = binding.txtNoControl.text.toString().trim()

            if (nombre.isEmpty() || noControl.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                val contacto = Agenda(nombre, noControl)
                listaAgenda.add(contacto)
                binding.txtContador.text = "Contactos agregados: ${listaAgenda.size}"

                binding.txtNombre.text.clear()
                binding.txtNoControl.text.clear()
            }
        }

        // Botón Ver Agenda (último contacto agregado)
        binding.btnVerAgenda.setOnClickListener {
            if (listaAgenda.isNotEmpty()) {
                val contacto = listaAgenda.last()
                val intent = Intent(this, DetallesActivity::class.java)
                intent.putExtra("nombre", contacto.nombre)
                intent.putExtra("noControl", contacto.noControl)
                startActivity(intent)
            } else {
                Toast.makeText(this, "No hay contactos agregados", Toast.LENGTH_SHORT).show()
            }
        }

        // Buscar contacto por número de control en txtBuscar
        binding.txtBuscar.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE) {
                val buscarNoControl = binding.txtBuscar.text.toString().trim()

                if (buscarNoControl.isNotEmpty()) {
                    val contactoEncontrado = listaAgenda.find { it.noControl == buscarNoControl }

                    if (contactoEncontrado != null) {
                        val intent = Intent(this, DetallesActivity::class.java)
                        intent.putExtra("nombre", contactoEncontrado.nombre)
                        intent.putExtra("noControl", contactoEncontrado.noControl)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "No se encontró el contacto", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Ingresa un número para buscar", Toast.LENGTH_SHORT).show()
                }
                true
            } else {
                false
            }
        }
    }
}
