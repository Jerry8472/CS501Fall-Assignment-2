package com.example.assignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.assignment2.ui.theme.Assignment2Theme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import kotlinx.serialization.builtins.ArraySerializer


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPaddingValues ->
                    //Question 1
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPaddingValues),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .padding(9.dp)
                                    .size(120.dp)
                                    .background(Color.Blue)
                                    .border(10.dp, Color.Black)
                            ) {
                                ColorCard(color = Color.Blue, label = "Blue")
                            }
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .padding(12.dp)
                                    .size(100.dp)
                                    .background(Color.Green)
                                    .border(3.dp, Color.Black)
                            ) {
                                ColorCard(color = Color.Green, label = "Green")
                            }
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .padding(12.dp)
                                    .size(100.dp)
                                    .background(Color.Yellow)
                                    .border(3.dp, Color.Black)
                            ){
                                ColorCard(color = Color.Yellow, label = "Yellow")
                            }
                        }
                        //Question 2
                        ToggleCard()
                        //Question 3
                        KotlinPracticeScreen()
                    }
                }
            }
        }
    }
}

//Question 1
@Composable
fun ColorCard(color: Color, label: String) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .background(color)
    ) {
        Text(text = label, color = Color.White, fontSize = 18.sp)
    }
}

//Question 2
@Composable
fun ToggleCard() {
    var toggled by rememberSaveable {mutableStateOf(false)}

    val displayText = if (toggled) {
        "Kotlin was created by JetBrains!"
    } else {
        "Tap to see a fun fact"
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .padding(12.dp)
            .size(200.dp)
            .background(Color.Black)
            .border(3.dp, Color.Green)
            .clickable {toggled = !toggled}
    ) {
        Text(
            text = displayText,
            color = Color.White,
            fontSize = 12.sp,
        )
    }
}

//Question 3
@Composable
fun KotlinPracticeScreen() {
    var input by rememberSaveable { mutableStateOf("") }
    var nullableMsg: String? by rememberSaveable { mutableStateOf("Hello") }
    var counter by rememberSaveable { mutableStateOf(0)}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = input,
            onValueChange = {input = it},
            label = {Text("Enter an animal (cat, dog, fish)")},
            singleLine = true,
        )

        val res = when(input.trim().lowercase()) {
            "cat" -> "Meow"
            "dog" -> "woof"
            "fish" -> "Bob"
            else -> "Unknown"
        }
        Text(text = "Animal sound: $res", fontSize = 18.sp)

        nullableMsg?.let {msg ->
            Text(text = "Nullable message: $msg", fontSize = 18.sp)
        }

        Text(text = "Counter: $counter", fontSize = 18.sp)
        Button(onClick = {
            if (counter < 5) counter++
        }) {
            Text("Increment Counter")
        }

        Button(onClick = {nullableMsg = null}) {
            Text("Clear nullable message")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Assignment2Theme {

    }
}