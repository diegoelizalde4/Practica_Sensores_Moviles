package com.example.myapplication // <-- ¡ACTUALIZADO!

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class SensorListActivity : AppCompatActivity() {

    private lateinit var sensorManager: SensorManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor_list)

        val tvSensorList = findViewById<TextView>(R.id.tvSensorList)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager

        val deviceSensors: List<Sensor> = sensorManager.getSensorList(Sensor.TYPE_ALL)

        val sb = StringBuilder()
        sb.append("Sensores Disponibles en este Dispositivo (${deviceSensors.size}):\n\n")

        deviceSensors.forEach { sensor ->
            sb.append("Nombre: ${sensor.name}\n")
            sb.append("Tipo: ${sensor.stringType}\n")
            sb.append("Vendedor: ${sensor.vendor}\n")
            sb.append("---------------------------------\n")
        }

        tvSensorList.text = sb.toString()
    }
}