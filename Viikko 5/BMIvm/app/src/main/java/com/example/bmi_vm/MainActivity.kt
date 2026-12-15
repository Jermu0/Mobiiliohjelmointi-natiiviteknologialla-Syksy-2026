package com.example.bmi_vm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmi_vm.ui.theme.BMIvmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BMIvmTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BMIApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun BMIApp ( modifier: Modifier = Modifier, bmiViewModel:BMIViewModel = viewModel() ) {
    Column(
        modifier = modifier.padding(all = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Heading("BMI-calculator")

        HeightField(
            heightInput = bmiViewModel.heightInput,
            onValueChange = { bmiViewModel.heightInput = it})

        WeightField(
            weightInput = bmiViewModel.weightInput,
            onValueChange = { bmiViewModel.weightInput = it })


        Text(
            text = "Your BMI is %.1f".format(bmiViewModel.BMI),
            color = MaterialTheme.colorScheme.secondary,
        )
    }

}

@Composable
fun Heading(title: String) {
    Text (
        text = title,
        fontSize = 24.sp,
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 16.dp)
    )
}

@Composable
fun WeightField(
    weightInput: String,
    onValueChange:(String) -> Unit,
) {
    OutlinedTextField(
        value = weightInput,
        onValueChange = onValueChange,
        label = {Text(text="Enter weight")},
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun HeightField(
    heightInput: String,
    onValueChange:(String) -> Unit,
) {
    OutlinedTextField(
        value = heightInput,
        onValueChange = onValueChange,
        label = {Text(text="Enter height")},
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}


