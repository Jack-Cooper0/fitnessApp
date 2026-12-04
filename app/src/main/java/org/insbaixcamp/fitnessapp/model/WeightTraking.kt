package org.insbaixcamp.fitnessapp.model

import java.util.Calendar

data class WeightTraking (
    var data: Long = Calendar.getInstance().timeInMillis,
    var pes: Double = 0.0
){


}