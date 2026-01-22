package com.hugodev.calculadorabasica.Calculadora.domain.useCase

import com.hugodev.calculadorabasica.Calculadora.domain.model.Calculator

class CalculatorUseCase {

    private val calculator = Calculator()

    fun ejecutar(a: Double, b: Double, operacion: String): Double {
        return calculator.calcular(a, b, operacion)
    }
}
