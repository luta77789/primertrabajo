package com.example.miperfilinteractivoapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miperfilinteractivoapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.botonPerfil.setOnClickListener {
            generarPerfil()
        }
    }

    private fun generarPerfil() {

        val nombre = binding.editNombre.text.toString().trim()
        val edadTexto = binding.editEdad.text.toString().trim()

        // Validación de campos vacíos
        if (nombre.isEmpty() || edadTexto.isEmpty()) {
            binding.textResultado.text =
                "⚠️ Por favor, completa todos los campos"
            return
        }

        // Conversión segura
        val edad = edadTexto.toIntOrNull()

        if (edad == null || edad <= 0) {
            binding.textResultado.text = "❌ Edad no válida"
            return
        }

        // Profesión seleccionada
        val profesion = when (binding.radioGrupoProfesion.checkedRadioButtonId) {
            R.id.radioEstudiante -> "Estudiante"
            R.id.radioDesarrollador -> "Desarrollador/a"
            R.id.radioProfesor -> "Profesor/a"
            else -> "Sin especificar"
        }

        // Mensaje según rango de edad
        val mensaje = when {
            edad < 18 ->
                "¡Hola $nombre! 👋 Eres un/a joven $profesion"

            edad in 18..25 ->
                "¡Hola $nombre! ✨ Un/a $profesion en plena formación"

            edad in 26..40 ->
                "¡Hola $nombre! 💼 Profesional activo/a como $profesion"

            else ->
                "¡Hola $nombre! 🌟 Con experiencia como $profesion"
        }

        binding.textResultado.text = mensaje
    }
}


