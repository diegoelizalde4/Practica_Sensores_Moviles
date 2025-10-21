package com.example.myapplication // <-- ¡ACTUALIZADO!

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import kotlin.math.abs

class AcelerometroActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null
    private lateinit var imageView: ImageView

    private val SHAKE_THRESHOLD = 2.5f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_acelerometro)

        imageView = findViewById(R.id.ivAcelerometro)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        if (accelerometer == null) {
            Toast.makeText(this, "No se encontró el Acelerómetro", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]

            if (abs(x) > SHAKE_THRESHOLD || abs(y) > SHAKE_THRESHOLD || abs(z) > SHAKE_THRESHOLD) {
                imageView.setImageResource(R.drawable.ic_image_moved) // RECUERDA AÑADIR ESTA IMAGEN
            } else {
                imageView.setImageResource(R.drawable.ic_image_default) // RECUERDA AÑADIR ESTA IMAGEN
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onResume() {
        super.onResume()
        accelerometer?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}