package com.hugodev.calculadorabasica.Calculadora.domain.model

class Calculator {
    fun calcular(a: Double, b: Double, operacion: String): Double {
        return when (operacion) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> if (b != 0.0) a / b else Double.NaN
            else -> 0.0
        }
    }
}
