package com.example.corrutinesapp_2026_ii.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class MainViewModel:ViewModel() {

    var resultState by mutableStateOf("Esperando respuesta")
        private set

    var countTime1 by mutableStateOf(0)
        private set

    var countTime2 by mutableStateOf(0)
        private set

    private var contadorJob: Job? = null

    fun iniciarContadores() {
        contadorJob?.cancel()
        countTime1 = 0
        countTime2 = 0
        resultState = "Esperando respuesta"

        contadorJob = viewModelScope.launch {
            try {
                ejecutarContador1()
                ejecutarContador2()
                resultState = "Respuestas obtenidas de la web"
            } catch (e: CancellationException) {
                resultState = "Procesos interrumpidos"
            }
        }
    }

    private suspend fun ejecutarContador1() {
        for (i in 1..10) {
            delay(1000)
            countTime1 = i
        }
    }

    private suspend fun ejecutarContador2() {
        for (i in 1..10) {
            delay(1000)
            countTime2 = i
        }
    }

    fun cancelarContadores() {
        contadorJob?.cancel()
    }
}
