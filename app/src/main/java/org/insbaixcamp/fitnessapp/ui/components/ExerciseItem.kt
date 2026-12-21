package org.insbaixcamp.fitnessapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.insbaixcamp.fitnessapp.data.Exercise


@Composable
fun ExerciseItem(exercise: Exercise) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val imageModifier = Modifier
                .size(80.dp)
                .padding(end = 8.dp)

            if (exercise.gifUrl.isNotEmpty()) {
                AsyncImage(
                    model = exercise.gifUrl,
                    contentDescription = exercise.name,
                    placeholder = rememberVectorPainter(Icons.Default.FitnessCenter),
                    error = rememberVectorPainter(Icons.Default.BrokenImage),
                    contentScale = ContentScale.Crop,
                    modifier = imageModifier
                )
            } else {
                Image(
                    painter = rememberVectorPainter(Icons.Default.BrokenImage),
                    contentDescription = exercise.name,
                    modifier = imageModifier
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                val locale = LocalConfiguration.current.locales[0]
                Text(
                    text = exercise.name.replaceFirstChar {
                        if (it.isLowerCase()) it.titlecase(locale) else it.toString()
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                if (exercise.bodyParts.isNotEmpty()) {
                    Text(
                        text = exercise.bodyParts.joinToString(", "),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ExerciseItemPreview(){
    val exercise = Exercise(
        exerciseId = "1",
        name = "Pull-ups", gifUrl = "https://lorem.com/400/400"
        , bodyParts = listOf("Pecho", "Tríceps"),
        equipments = listOf("Barra", "Máquina de pull-ups"),
        targetMuscles = listOf("Pecho", "Tríceps"),
        instructions = listOf("Fem un pull-up", "Fem un altre pull-up"))
    ExerciseItem(exercise)
}
