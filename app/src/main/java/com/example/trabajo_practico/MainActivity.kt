package com.example.trabajo_practico

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val respuesta = result.data?.getStringExtra("respuesta")
            val txtRespuesta = findViewById<TextView>(R.id.txtRespuesta)
            txtRespuesta.text = "Respuesta recibida: $respuesta"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnEnviar = findViewById<Button>(R.id.btnEnviar)
        val edtCodigo = findViewById<EditText>(R.id.edtcodigo)

        btnEnviar.setOnClickListener {
            // Se renombra la variable a "textoCodigo" para evitar conflicto con la clase "codigo"
            val textoCodigo = edtCodigo.text.toString()
            val intent = Intent(this, codigo::class.java)
            intent.putExtra("codigo", textoCodigo)
            launcher.launch(intent)
        }
    }
}
