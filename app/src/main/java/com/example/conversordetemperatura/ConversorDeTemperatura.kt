package com.example.conversordetemperatura

class ConversorDeTemperatura {

    fun celsiusParaFahrenheit(celsius: Double) : Double {
        return (celsius * 9/5) + 32
    }

    fun fahrenheitParaCelsius(fahrenheit : Double) : Double{
        return (fahrenheit - 32) * 5/9
    }
}