package com.example.composebasicslab



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TaskCard(
    title: String,
    description: String,
    priority: String
) {

    val borderColor = when(priority) {
        "High" -> Color.Red
        "Medium" -> Color(0xFFFF9800)
        else -> Color.Green
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Row {

            Box(
                modifier = Modifier
                    .width(8.dp)
                    .height(100.dp)
                    .background(borderColor)
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = title,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = description)

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = priority)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskCardPreview() {

    Column {

        TaskCard(
            "Finish Assignment",
            "Complete Compose lab exercises",
            "High"
        )

        TaskCard(
            "Read Notes",
            "Study Jetpack Compose basics",
            "Medium"
        )

        TaskCard(
            "Practice",
            "Build small Compose apps",
            "Low"
        )
    }
}