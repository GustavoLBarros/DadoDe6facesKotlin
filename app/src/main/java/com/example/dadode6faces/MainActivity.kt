package com.example.dadode6faces

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            val face = findViewById<ImageView>(R.id.imageView)
            val button = findViewById<Button>(R.id.button)
            button.setOnClickListener {
                val frase = findViewById<TextView>(R.id.textView)
                val numeroFace = (1..6).random()
                frase.setText("Número sorteado: $numeroFace")
                when(numeroFace){
                    1 -> face.setImageResource(R.drawable.face1)
                    2 -> face.setImageResource(R.drawable.face2)
                    3 -> face.setImageResource(R.drawable.face3)
                    4 -> face.setImageResource(R.drawable.face4)
                    5 -> face.setImageResource(R.drawable.face5)
                    6 -> face.setImageResource(R.drawable.face6)
                }
            }
            insets
        }
    }
}