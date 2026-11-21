package com.example.costofelecricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.costofelecricity.ui.theme.CostOfElecricityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CostOfElecricityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CostOfElectricityScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CostOfElectricityScreen (
    modifier: Modifier = Modifier
) {
    var consumption by remember {
        mutableStateOf("1000")
    }

    val consumptionValue: Int? =
        consumption.toIntOrNull()
    var price by remember {
        mutableFloatStateOf(0.25f)
    }

    var vat by remember {
        mutableStateOf(false)
    }


    val cost: Float? =
        if (consumptionValue != null) {
            price * consumptionValue

        } else {
            null
        }

    val vatResult: Float? =
        if (cost != null) {
            if (vat) {
                cost * 0.10f
            } else {
                cost * 0.24f
                }
            } else {
                null
        }

    val payment: Float ? =
        if (cost != null) {
            if ( vatResult != null) {
                cost + vatResult
            } else {
                null
            }
        } else {
            null
        }




    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text="Cost Electricity",
            color = MaterialTheme.colorScheme.primary,
            fontSize = MaterialTheme.typography.titleLarge.fontSize,

        )
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value =  consumption,
            onValueChange = { newValue -> consumption = newValue
            },
            label = {
                Text( "Consumption in kWh")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

        )

        Text(text= "Price/kWh ${price}")

        Slider(
            value = price,
            onValueChange = { newValue -> price = newValue},
            valueRange = 0f..1f,
            steps = 99
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = vat,
                onCheckedChange = { newValue ->
                    vat = newValue
                }
            )
            Text("VAT 10%")
        }

        Surface(
            modifier = Modifier
                .size(72.dp)
                .align(Alignment.CenterHorizontally),
            color = MaterialTheme.colorScheme.primary
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(text = "%.0f €".format(payment ?: 0f))
            }
        }

    }


}