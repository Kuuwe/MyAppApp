package com.example.myappapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myappapp.ui.theme.MyAppAppTheme

fun greetStudent(name: String): String{
    return "Welcome , $name"
}
fun getScore(score: Int): String{
    return if (score >= 80) "Distinction"
    else if (score>= 60) "Credit"
    else if (score >= 50) "Pass"
    else "Fail"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppAppTheme {
                StudentScreenPreview()
            }


            }
        }
    }


@Composable
fun StudentScreen(modifier: Modifier = Modifier) {
    MyAppAppTheme {
        val name = "Student"
        val score = 65
        val grade = getScore(score)

        Column() {
            Text(
                text = greetStudent(name)
            )

            Text(
                text = "Your score = $score"
            )
            Text(
                text = "Your Grade = $grade"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudentScreenPreview() {
    MyAppAppTheme {
        StudentScreen()
    }
}