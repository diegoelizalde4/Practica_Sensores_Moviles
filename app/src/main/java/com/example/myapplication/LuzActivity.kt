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

class LuzActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null
    private lateinit var imageView: ImageView
    private lateinit var tvLuxValue: TextView

    private val LUZ_THRESHOLD = 20.0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_luz)

        imageView = findViewById(R.id.ivLuz)
        tvLuxValue = findViewById(R.id.tvLuxValue)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        if (lightSensor == null) {
            Toast.makeText(this, "No se encontró el Sensor de Luz", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_LIGHT) {
            val lux = event.values[0]
            tvLuxValue.text = "Valor (Lux): $lux"

            if (lux < LUZ_THRESHOLD) {
                imageView.setImageResource(R.drawable.ic_moon) // RECUERDA AÑADIR ESTA IMAGEN
            } else {
                imageView.setImageResource(R.drawable.ic_sun) // RECUERDA AÑADIR ESTA IMAGEN
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onResume() {
        super.onResume()
        lightSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}