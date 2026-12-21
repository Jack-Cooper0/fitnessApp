package org.insbaixcamp.fitnessapp.ui.screen

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.insbaixcamp.fitnessapp.model.WeightTraking
import org.insbaixcamp.fitnessapp.tools.CalcularImc
import org.insbaixcamp.fitnessapp.ui.components.WeightTrackingItem
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

@Composable
fun WeightTrackingScreen(
    pesActual: Double,
    pesObjectiu: Double,
    alçada: Int
) {
    val TAG = "WeightTrackingScreen"
    val weightTrackingList = remember { mutableStateListOf<WeightTraking>() }
    var pesActualState by remember { mutableStateOf(pesActual) }
    var pesNouText by remember { mutableStateOf(pesActual.toString()) }

    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(top = 16.dp)) {
            Card(
                Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                Text("pes actual")
                Text("$pesActualState Kg")
            }
            Card(
                Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                Text("pes objectiu")
                Text("$pesObjectiu Kg")
            }
            Card(
                Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                Text("IMC")
                val imc = CalcularImc.calcularImc(pesActualState, alçada)
                Text(imc.toString())
            }
        }
        Text("Registra un nou pes")
        OutlinedTextField(
            value = pesNouText,
            onValueChange = { pesNouText = it },
            label = { Text("Pes en Kg") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        )
        Button(
            onClick = {
                val pesDouble = pesNouText.toDoubleOrNull()
                if (pesDouble != null && pesDouble > 0.0) {
                    val data = System.currentTimeMillis()
                    val weightTracking = WeightTraking(data, pesDouble)
                    weightTrackingList.add( weightTracking)
                    pesActualState = pesDouble
                    Log.i(TAG, "Object weightTracking: $weightTracking")
                    Log.i(TAG, "List weightTracking: $weightTrackingList")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text("Guardar pes")
        }
        Text(
            "Evolució del pes",
            Modifier.padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 16.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        )
        Text(
            text = "Últims registres",
            Modifier.padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 16.dp)
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(
                items = weightTrackingList,
                key = { weightTracking -> weightTracking.data }
            ) { weightTracking ->
                WeightTrackingItem(weightTracking)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingScreenPreview() {
    FitnessAppTheme {
        WeightTrackingScreen(
            pesActual = 75.0,
            pesObjectiu = 70.0,
            alçada = 175
        )
    }
}