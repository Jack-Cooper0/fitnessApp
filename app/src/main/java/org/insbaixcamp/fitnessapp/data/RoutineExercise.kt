package org.insbaixcamp.fitnessapp.data

data class RoutineExercise(
    val exerciseId: String = "",
    val reps: Int = 0,
    val weight: Double = 0.0,
    val rest: Int = 0,
    val sets: Int = 0
)
