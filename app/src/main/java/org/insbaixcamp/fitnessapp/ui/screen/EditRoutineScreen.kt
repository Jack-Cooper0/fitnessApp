package org.insbaixcamp.fitnessapp.ui.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import org.insbaixcamp.fitnessapp.data.Exercise
import org.insbaixcamp.fitnessapp.data.RoutineExercise
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import org.insbaixcamp.fitnessapp.vm.ExerciseViewModel
import java.util.Locale.getDefault

@Composable
fun EditRoutineScreen(
    exerciseViewModel: ExerciseViewModel = viewModel(),
    onBack: () -> Unit = {},
    onRoutineSaved: () -> Unit = {}
) {
    val context = LocalContext.current
    var routineName by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    val selectedExercises = remember { mutableStateListOf<RoutineExercise>() }

    var exerciseToConfigure by remember { mutableStateOf<Exercise?>(null) }
    var isSaving by remember { mutableStateOf(false) }

    val apiExercises = exerciseViewModel.exercises.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Tornar"
                )
            }
            Text(
                text = "Crear / Editar Rutina",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        OutlinedTextField(
            value = routineName,
            onValueChange = { routineName = it },
            label = { Text("Nom de la rutina") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Cercar exercici de la API...") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tria els exercicis (${selectedExercises.size} afegits)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (exerciseViewModel.isLoading && apiExercises.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Carregant exercicis...")
                    }
                }
            } else if (apiExercises.isEmpty()) {
                item {
                    Text(
                        text = "No s'han trobat exercicis.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            } else {
                items(
                    items = apiExercises,
                    key = { it.exerciseId }
                ) { exercise ->
                    val isAlreadyAdded = selectedExercises.any { it.exerciseId == exercise.name }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isAlreadyAdded)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val imageModifier = Modifier
                                .size(60.dp)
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
                            val locale = LocalConfiguration.current.locales[0]
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = exercise.name.replaceFirstChar {
                                        if (it.isLowerCase()) it.titlecase(locale) else it.toString()
                                    },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                if (exercise.bodyParts.isNotEmpty()) {
                                    Text(
                                        text = exercise.bodyParts.joinToString(", "),
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (isAlreadyAdded) {
                                OutlinedButton(
                                    onClick = {
                                        selectedExercises.removeAll { it.exerciseId == exercise.name }
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Afegit"
                                    )
                                    Spacer(modifier = Modifier.padding(horizontal = 2.dp))
                                    Text("Afegit")
                                }
                            } else {
                                Button(
                                    onClick = { exerciseToConfigure = exercise }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Afegir"
                                    )
                                    Spacer(modifier = Modifier.padding(horizontal = 2.dp))
                                    Text("Afegir")
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (routineName.isBlank()) {
                    Toast.makeText(context, "Introdueix un nom per la rutina", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (selectedExercises.isEmpty()) {
                    Toast.makeText(context, "Tria almenys un exercici", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                isSaving = true
                val db = Firebase.firestore
                val userId = Firebase.auth.currentUser?.uid ?: "anonymous"

                val routineData = hashMapOf(
                    "name" to routineName,
                    "userId" to userId,
                    "exercises" to selectedExercises.map {
                        mapOf(
                            "exerciseId" to it.exerciseId,
                            "sets" to it.sets,
                            "reps" to it.reps,
                            "weight" to it.weight,
                            "rest" to it.rest
                        )
                    },
                    "timestamp" to System.currentTimeMillis()
                )

                db.collection("users").document(userId).collection("/routines")
                    .add(routineData)
                    .addOnSuccessListener {
                        isSaving = false
                        Toast.makeText(context, "Rutina guardada a Firestore!", Toast.LENGTH_SHORT).show()
                        routineName = ""
                        selectedExercises.clear()
                        onRoutineSaved()
                        onBack()
                    }
                    .addOnFailureListener { e ->
                        isSaving = false
                        Toast.makeText(context, "Error en guardar: ${e.message}", Toast.LENGTH_LONG).show()
                    }
            },
            enabled = !isSaving,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (isSaving) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                Text(text = "Guardar rutina a Firestore")
            }
        }
    }

    exerciseToConfigure?.let { exercise ->
        ConfigureExerciseDialog(
            exerciseName = exercise.name,
            onDismiss = { exerciseToConfigure = null },
            onSaveExercise = { routineExercise ->
                selectedExercises.removeAll { it.exerciseId == exercise.name }
                selectedExercises.add(routineExercise)
                exerciseToConfigure = null
            }
        )
    }
}

@Composable
fun ConfigureExerciseDialog(
    exerciseName: String,
    onDismiss: () -> Unit,
    onSaveExercise: (RoutineExercise) -> Unit
) {
    var setsText by remember { mutableStateOf("3") }
    var repsText by remember { mutableStateOf("10") }
    var weightText by remember { mutableStateOf("0.0") }
    var restText by remember { mutableStateOf("60") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Configurar: $exerciseName") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = setsText,
                    onValueChange = { setsText = it },
                    label = { Text("Sèries (Sets)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = repsText,
                    onValueChange = { repsText = it },
                    label = { Text("Repeticions (Reps)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = weightText,
                    onValueChange = { weightText = it },
                    label = { Text("Pes (kg)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = restText,
                    onValueChange = { restText = it },
                    label = { Text("Descans (segons)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val sets = setsText.toIntOrNull() ?: 1
                    val reps = repsText.toIntOrNull() ?: 1
                    val weight = weightText.toDoubleOrNull() ?: 0.0
                    val rest = restText.toIntOrNull() ?: 0

                    val exercise = RoutineExercise(
                        exerciseId = exerciseName,
                        sets = sets,
                        reps = reps,
                        weight = weight,
                        rest = rest
                    )
                    onSaveExercise(exercise)
                }
            ) {
                Text("Afegir a la rutina")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel·lar")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun EditRoutineScreenPreview() {
    FitnessAppTheme {
        EditRoutineScreen()
    }
}
