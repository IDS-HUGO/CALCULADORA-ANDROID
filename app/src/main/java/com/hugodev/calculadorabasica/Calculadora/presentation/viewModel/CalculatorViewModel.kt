package com.hugodev.calculadorabasica.Calculadora.presentation.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.hugodev.calculadorabasica.Calculadora.domain.useCase.CalculatorUseCase

class CalculatorViewModel : ViewModel() {

    private val calculatorUseCase = CalculatorUseCase()

    // Variables internas para la lógica
    private var primerNumero = 0.0
    private var operacionActual = ""
    private var esNuevoNumero = true // Indica si el siguiente dígito reemplaza al actual

    private val _resultado = MutableLiveData("0")
    val resultado: LiveData<String> = _resultado

    private val _ecuacion = MutableLiveData("")
    val ecuacion: LiveData<String> = _ecuacion

    fun presionarNumero(numero: String) {
        if (esNuevoNumero) {
            _resultado.value = numero
            esNuevoNumero = false
        } else {
            // Evitar múltiples puntos decimales
            if (numero == "." && _resultado.value?.contains(".") == true) return
            _resultado.value = (_resultado.value ?: "") + numero
        }
        // Actualizamos la parte de arriba
        _ecuacion.value = (_ecuacion.value ?: "") + numero
    }

    fun presionarOperacion(operacion: String) {
        primerNumero = _resultado.value?.toDoubleOrNull() ?: 0.0
        operacionActual = operacion
        esNuevoNumero = true

        // Formateamos la ecuación de arriba para mostrar la operación
        _ecuacion.value = "$primerNumero $operacion "
    }

    fun limpiar() {
        _resultado.value = "0"
        _ecuacion.value = ""
        primerNumero = 0.0
        operacionActual = ""
        esNuevoNumero = true
    }

    fun borrarUltimo() {
        val actual = _resultado.value ?: ""
        if (actual.isNotEmpty() && actual != "0") {
            val nuevo = if (actual.length == 1) "0" else actual.dropLast(1)
            _resultado.value = nuevo
            _ecuacion.value = _ecuacion.value?.dropLast(1) ?: ""
            if (nuevo == "0") esNuevoNumero = true
        }
    }

    fun calcular() {
        val segundoNumero = _resultado.value?.toDoubleOrNull() ?: 0.0

        if (operacionActual.isNotEmpty()) {
            // Llamamos a tu UseCase con los datos reales
            val resultadoFinal = calculatorUseCase.ejecutar(primerNumero, segundoNumero, operacionActual)

            // Formateamos el resultado para quitar el .0 si es entero
            val resultadoStr = if (resultadoFinal % 1 == 0.0) {
                resultadoFinal.toInt().toString()
            } else {
                resultadoFinal.toString()
            }

            _ecuacion.value = "$primerNumero $operacionActual $segundoNumero ="
            _resultado.value = resultadoStr

            // Preparar para la siguiente operación
            operacionActual = ""
            esNuevoNumero = true
        }
    }
}