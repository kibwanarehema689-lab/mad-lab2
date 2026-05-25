package com.example.composebasicslab



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun QuadrantItem(title: String, description: String, color: Color) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = title,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = description)
    }
}

@Composable
fun FourQuadrant() {

    Column(modifier = Modifier.fillMaxSize()) {

        Row(modifier = Modifier.weight(1f)) {

            Box(modifier = Modifier.weight(1f)) {
                QuadrantItem(
                    "Text",
                    "Displays text on screen",
                    Color.Green
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                QuadrantItem(
                    "Image",
                    "Displays images",
                    Color.Yellow
                )
            }
        }

        Row(modifier = Modifier.weight(1f)) {

            Box(modifier = Modifier.weight(1f)) {
                QuadrantItem(
                    "Row",
                    "Places items horizontally",
                    Color.Cyan
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                QuadrantItem(
                    "Column",
                    "Places items vertically",
                    Color.LightGray
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FourQuadrantPreview() {
    FourQuadrant()
}