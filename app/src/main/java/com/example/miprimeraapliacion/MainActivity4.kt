package com.example.miprimeraapliacion

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)

        val numero1 : EditText = findViewById(R.id.ed_numero1)
        val numero2 : EditText = findViewById(R.id.ed_numero2)
        val resultado : TextView = findViewById(R.id.tx_resultado)
        val spOperacionesMat : Spinner = findViewById(R.id.spOperaciones)
        val calcular : Button = findViewById(R.id.btn_calcular)


        val opcionesSpinner = arrayOf(
            "Sumar"
            , "Dividir"
            , "Multiplicar"
        )

        val adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, opcionesSpinner)

        spOperacionesMat.adapter = adaptador

        val opcionesSpinner2 = arrayOf(
            "Iphone"
            , "Samsung"
            , "Xiaomi"
            , "Huawei"
            , "Nokia"
        )

        // lee el elemento seleccionado del spinner
        var str_op_selected = spOperacionesMat.selectedItem.toString()

        val toast = Toast.makeText(this, str_op_selected, Toast.LENGTH_SHORT)
        toast.show()

        //calcular.setOnClickListener{
        //    val nuevaVentana = Intent(this, MainActivity5::class.java)
        //}

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}