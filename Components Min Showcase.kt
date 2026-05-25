package com.example.composebasicslab




import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentsShowcase() {

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text("Components")
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "This is a Card",
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { }) {
                Text("Button")
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(onClick = { }) {
                Text("Outlined Button")
            }

            Spacer(modifier = Modifier.height(10.dp))

            TextButton(onClick = { }) {
                Text("Text Button")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ComponentsShowcasePreview() {
    ComponentsShowcase()
}