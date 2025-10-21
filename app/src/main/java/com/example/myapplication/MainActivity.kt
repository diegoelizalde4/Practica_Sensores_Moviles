package com.example.myapplication // <-- ¡ACTUALIZADO!

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnListaSensores).setOnClickListener {
            startActivity(Intent(this, SensorListActivity::class.java))
        }

        findViewById<Button>(R.id.btnMagnetico).setOnClickListener {
            startActivity(Intent(this, MagneticoActivity::class.java))
        }

        findViewById<Button>(R.id.btnProximidad).setOnClickListener {
            startActivity(Intent(this, ProximidadActivity::class.java))
        }

        findViewById<Button>(R.id.btnAcelerometro).setOnClickListener {
            startActivity(Intent(this, AcelerometroActivity::class.java))
        }

        findViewById<Button>(R.id.btnLuz).setOnClickListener {
            startActivity(Intent(this, LuzActivity::class.java))
        }
    }
}