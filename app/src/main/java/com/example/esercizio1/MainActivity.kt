package com.example.esercizio1

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var buttone: Button
    private lateinit var modificatore: EditText
    private lateinit var visualizzatore: TextView
    private lateinit var checkbox1: CheckBox
    private lateinit var checkbox2: CheckBox

    var incremento: Int=0
    var totale: Int=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        buttone = findViewById<Button>(R.id.Buttone)
        modificatore = findViewById<EditText>(R.id.Modificatore)
        visualizzatore = findViewById<TextView>(R.id.Visualizzatore)
        checkbox1 = findViewById<CheckBox>(R.id.checkBox1)
        checkbox2 = findViewById<CheckBox>(R.id.checkBox2)

       buttone.setOnClickListener {
           if (checkbox1.isChecked==false){
               incremento=modificatore.text.toString().toInt()
               if (checkbox2.isChecked==true){
                   totale=totale-incremento
                   visualizzatore.text=totale.toString()
               }
               else{
                   totale=totale+incremento
                   visualizzatore.text=totale.toString()
               }
           }
       }

    }

}