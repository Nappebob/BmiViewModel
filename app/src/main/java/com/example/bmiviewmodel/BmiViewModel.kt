package com.example.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var heightInput by mutableStateOf("")
        private set

    var weightInput by mutableStateOf("")
        private set

    var bmiResult by mutableStateOf<Double?>(null)
        private set

    val bmi: Double?
        get() = bmiResult

    fun onHeightChange(newHeight: String) {
        heightInput = newHeight
    }

    fun onWeightChange(newWeight: String) {
        weightInput = newWeight
    }

    fun calculateBmi() {
        val height = heightInput.replace(',', '.').toDoubleOrNull()
        val weight = weightInput.replace(',', '.').toDoubleOrNull()

        bmiResult = if (height != null && weight != null && height > 0.0) {
            weight / (height * height)
        } else {
            null
        }
    }

    fun reset() {
        heightInput = ""
        weightInput = ""
        bmiResult = null
    }
}
