package org.insbaixcamp.fitnessapp.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.insbaixcamp.fitnessapp.model.WeightTraking

@Composable
fun WeightTrackingItem( weightTraking: WeightTraking){
    Row() {

        Text(text = formatDate(weightTraking.data))
        Text("${weightTraking.pes} Kg")
    }
}

@Preview
@Composable
fun WeightTrackingItemPreview(){
    WeightTrackingItem(WeightTraking())
}