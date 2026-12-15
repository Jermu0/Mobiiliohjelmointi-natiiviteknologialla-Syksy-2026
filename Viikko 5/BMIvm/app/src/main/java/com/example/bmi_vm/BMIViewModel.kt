package com.example.bmi_vm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BMIViewModel: ViewModel() {
    var weightInput by mutableStateOf("")

    var heightInput by mutableStateOf("")

    val weight: Int
        get () {
            return weightInput.toIntOrNull() ?: 0
        }

    val height: Double
        get () {
            return heightInput.toDoubleOrNull() ?: 0.0
        }

    val BMI: Double
        get () {
            return if (weight>0) weight / (height * height) else 0.0
        }
}