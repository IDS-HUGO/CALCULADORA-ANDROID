package com.hugodev.calculadorabasica.Ahorcado.presentation.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AhorcadoViewModel : ViewModel() {

    private val palabras = listOf("ANDROID", "KOTLIN", "ESTUDIO", "COMPUTADORA", "HUGO", "PROGRAMACION")

    private val _palabraOculta = MutableLiveData("")
    val palabraOculta: LiveData<String> = _palabraOculta

    private val _intentos = MutableLiveData(6)
    val intentos: LiveData<Int> = _intentos

    private val _letrasUsadas = MutableLiveData<Set<Char>>(emptySet())
    val letrasUsadas: LiveData<Set<Char>> = _letrasUsadas

    private var palabraReal = ""

    init {
        reiniciarJuego()
    }

    fun reiniciarJuego() {
        palabraReal = palabras.random().uppercase()
        _intentos.value = 6
        _letrasUsadas.value = emptySet()
        actualizarPalabraOculta()
    }

    private fun actualizarPalabraOculta() {
        val visual = palabraReal.map { letra ->
            if (_letrasUsadas.value?.contains(letra) == true) letra else '_'
        }.joinToString(" ")
        _palabraOculta.value = visual
    }

    fun presionarLetra(letra: Char) {
        if (_intentos.value!! <= 0 || _palabraOculta.value?.contains('_') == false) return
        if (_letrasUsadas.value?.contains(letra) == true) return

        // Agregar letra a usadas
        val nuevasLetras = _letrasUsadas.value!! + letra
        _letrasUsadas.value = nuevasLetras

        // Si la letra no está, restar vida
        if (!palabraReal.contains(letra)) {
            _intentos.value = _intentos.value!! - 1
        }

        actualizarPalabraOculta()
    }

    fun gano(): Boolean = _palabraOculta.value?.contains('_') == false
    fun perdio(): Boolean = _intentos.value!! <= 0
}