package com.example.miprimeraapliacion

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.miprimeraapliacion.funciones.OpMatematicas

class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        val edValorUno : EditText = findViewById(R.id.ed_valor_uno)
        val edValorDos : EditText = findViewById(R.id.ed_valor_dos)
        val txResultado : TextView = findViewById(R.id.tx_resultado)
        val btnCalcular : Button = findViewById(R.id.btn_calcular)

        btnCalcular.setOnClickListener {
            var numeroUno : Int = edValorUno.text.toString().toIntOrNull() ?: 0
            var numeroDos: Int = edValorDos.text.toString().toIntOrNull() ?: 0

            //txResultado.text = OpMatematicas.dividirValores(numeroUno, numeroDos)

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}