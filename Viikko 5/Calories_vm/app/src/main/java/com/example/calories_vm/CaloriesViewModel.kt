package com.example.calories_vm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CaloriesViewModel: ViewModel() {
    var weightInput by mutableStateOf("")

    val weight: Int
        get () {
            return weightInput.toIntOrNull() ?: 0
        }

    var male by mutableStateOf(true)

    var intensity by mutableStateOf(1.3f)

    var result by mutableStateOf(0)

    val BMImale: Double
        get () {
            return if (weight>0) (((879 + 10.2 * weight) * intensity)) else 0.0
        }

    val BMIfemale: Double
        get () {
            return if (weight>0) (((795 + 7.18 * weight)*intensity)) else 0.0
        }

}