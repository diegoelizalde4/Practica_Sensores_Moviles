package com.example.myapplication // <-- ¡ACTUALIZADO!

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import kotlin.math.sqrt

class MagneticoActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var magneticSensor: Sensor? = null
    private lateinit var imageView: ImageView
    private lateinit var tvFuerza: TextView

    private val FUERZA_THRESHOLD = 100.0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_magnetico)

        imageView = findViewById(R.id.ivMagnetico)
        tvFuerza = findViewById(R.id.tvFuerza)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        magneticSensor = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

        if (magneticSensor == null) {
            Toast.makeText(this, "No se encontró el Sensor Magnético", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_MAGNETIC_FIELD) {
            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]

            val magnitud = sqrt(x * x + y * y + z * z)

            tvFuerza.text = "Fuerza: %.2f µT".format(magnitud)

            if (magnitud > FUERZA_THRESHOLD) {
                imageView.setImageResource(R.drawable.ic_magnet_strong) // RECUERDA AÑADIR ESTA IMAGEN
            } else {
                imageView.setImageResource(R.drawable.ic_magnet_normal) // RECUERDA AÑADIR ESTA IMAGEN
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onResume() {
        super.onResume()
        magneticSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}