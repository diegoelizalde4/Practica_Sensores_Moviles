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

class ProximidadActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var proximitySensor: Sensor? = null
    private lateinit var imageView: ImageView
    private lateinit var tvDistancia: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_proximidad)

        imageView = findViewById(R.id.ivProximidad)
        tvDistancia = findViewById(R.id.tvDistancia)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)

        if (proximitySensor == null) {
            Toast.makeText(this, "No se encontró el Sensor de Proximidad", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_PROXIMITY) {
            val distancia = event.values[0]

            if (distancia < proximitySensor!!.maximumRange) {
                imageView.setImageResource(R.drawable.ic_phone_to_ear) // RECUERDA AÑADIR ESTA IMAGEN
                tvDistancia.text = "Distancia: Cerca ($distancia cm)"
            } else {
                imageView.setImageResource(R.drawable.ic_phone_in_hand) // RECUERDA AÑADIR ESTA IMAGEN
                tvDistancia.text = "Distancia: Lejos ($distancia cm)"
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onResume() {
        super.onResume()
        proximitySensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}