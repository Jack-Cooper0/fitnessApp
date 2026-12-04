package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

@Composable
fun RoutineScreen (){
    Column(Modifier.fillMaxWidth().fillMaxHeight()) {
        Text(text = "Rutines d'exercicis")
        LazyColumn(Modifier.fillMaxWidth().fillMaxHeight()) {

            }
        }
        Button(onClick = { /*TODO*/ }, modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 16.dp)) {
            Text(text = "Afegir rutina")
        }
    }








@Preview (showBackground = true)
@Composable
fun RoutineScreenPreview(){
    FitnessAppTheme {
        RoutineScreen()
    }
}