package com.example.conversordetemperatura

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.conversordetemperatura.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val conversorDeTemperatura = ConversorDeTemperatura()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConvert.setOnClickListener {
            val temp = binding.etTemperature.text.toString().toDoubleOrNull()
            if (temp != null) {
                val result = if (binding.rbCelsius.isChecked) {
                    conversorDeTemperatura.celsiusParaFahrenheit(temp)
                } else {
                    conversorDeTemperatura.fahrenheitParaCelsius(temp)
                }
                binding.tvResult.text = "$result"
            } else {
                binding.tvResult.text = "-"
                binding.etTemperature.setError("Digite um número válido")
            }
        }

    }
}