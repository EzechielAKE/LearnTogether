
package com.example.learntogether

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogether.ui.theme.LearnTogetherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogetherTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LearnImage(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LearnImage( modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)


    Column {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth(),

            )
        //titre
        Text(
            text = "Jetpack Compose tutorial",
            fontSize = 24.sp,
            textAlign = TextAlign.Justify,
            modifier = modifier.padding(16.dp)
        )
//Paragraphe1

        Text(
            text = "Jetpack Compose is a modern toolkit for building native Android UI. Compose\n" +
                    "simplifies and accelerates UI development on Android with less code,\n" +
                    "powerful tools, and intuitive Kotlin APIs.",
            fontSize = 15.sp,
            textAlign = TextAlign.Justify,
            modifier = modifier.padding(16.dp)
        )
//paragraphe2
        Text(
            text = "In this tutorial, you build a simple UI component with declarative functions.\n" +
                    "You call Compose functions to say what elements you want and the Compose\n" +
                    "compiler does the rest. Compose is built around Composable functions. These\n" +
                    "functions let you define your app\\'s UI programmatically because they let you\n" +
                    "describe how it should look and provide data dependencies, rather than focus\n" +
                    "on the process of the UI\\s construction, such as initializing an element and\n" +
                    "then attaching it to a parent. To create a Composable function, you add the\n" +
                    "@Composable annotation to the function name.",
            fontSize = 15.sp,
            textAlign = TextAlign.Justify ,
            modifier = modifier.padding(16.dp)
        )


    }
}

@Preview(showBackground = true)
@Composable
fun LearnPreview() {
    LearnTogetherTheme {
        LearnImage()

    }
}




