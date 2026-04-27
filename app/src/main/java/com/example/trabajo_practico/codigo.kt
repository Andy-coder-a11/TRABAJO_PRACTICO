package com.example.trabajo_practico

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class codigo : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_codigo)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // RECIBIR el dato enviado desde MainActivity
        val codigoRecibido = intent.getStringExtra("codigo")
        val txtMostrar = findViewById<TextView>(R.id.txtmostrar)
        txtMostrar.text = "¡SU CODIGO ES: $codigoRecibido!"

        val edtRespuesta = findViewById<EditText>(R.id.edtRespuesta)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        // EVENTO CLICK: regresar y ENVIAR datos de vuelta a MainActivity
        btnRegresar.setOnClickListener {
            val respuesta = edtRespuesta.text.toString()
            val intentRespuesta = Intent()
            intentRespuesta.putExtra("respuesta", respuesta)
            setResult(RESULT_OK, intentRespuesta)  // Enviar datos de regreso
            finish()  // Cerrar esta pantalla y volver a MainActivity
        }
    }
}
