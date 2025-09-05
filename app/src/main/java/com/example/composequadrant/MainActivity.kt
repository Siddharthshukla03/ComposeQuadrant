package com.example.composequadrant

import android.R.attr.bottom
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    ComposeQuadrantText(
                        name =  "Text composable",
                        name2 = "Displays text and follows the recommended Material Design guidelines.",
                        name3 = "Image composable",
                        name4 = "Creates a composable that lays out and draws a given Painter class object.",
                        name5 = "Row composable",
                        name6 = "A layout composable that places its children in a horizontal sequence.",
                        name7 = "Column composable",
                        name8 = "A layout composable that places its children in a vertical sequence."
                    )
            }
            }
        }
    }
}

@Composable
fun ComposeQuadrantText(name: String, name2: String, name3: String, name4: String, name5: String, name6: String, name7: String, name8: String, modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.End,
        modifier = Modifier

    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier
                    .weight(1f)
            )
            {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color(0xFFEADDFF)),
                    contentAlignment = Alignment.Center
                ){
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .padding(16.dp)
                    ) {
                        Text(
                            text = name,
                            textAlign = TextAlign.Justify,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .padding(bottom = 16.dp)
                        )
                        Text(
                            text = name2,
                            textAlign = TextAlign.Justify,
                            modifier = Modifier
                        )
                    }}
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color(0xFFD0BCFF)),
                    contentAlignment = Alignment.Center
                )
                {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .padding(16.dp)
                    ){
            Text(
                text = name3,
                textAlign = TextAlign.Justify,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 16.dp)
            )
            Text(
                text = name4,
                textAlign = TextAlign.Justify,
                modifier = Modifier
            )
                }
                }
            }
            Row(
                modifier = Modifier
                    .weight(1f)
            ){
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color(0xFFB69DF8)),
                    contentAlignment = Alignment.Center
            )
                {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .padding(16.dp)
                    ){
            Text(
                text = name5,
                textAlign = TextAlign.Justify,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 16.dp)
            )
            Text(
                text = name6,
                textAlign = TextAlign.Justify,
                modifier = Modifier
            )
            }
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color(0xFFF6EDFF)),
                    contentAlignment = Alignment.Center
                ){
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .padding(16.dp)
                    )
                    {
            Text(
                text = name7,
                textAlign = TextAlign.Justify,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 16.dp)
            )
            Text(
                text = name8,
                textAlign = TextAlign.Justify,
                modifier = Modifier
            )
            }
            }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeQuadrantTheme {
        ComposeQuadrantText(
            name =  "Text composable",
            name2 = "Displays text and follows the recommended Material Design guidelines.",
            name3 = "Image composable",
            name4 = "Creates a composable that lays out and draws a given Painter class object.",
            name5 = "Row composable",
            name6 = "A layout composable that places its children in a horizontal sequence.",
            name7 = "Column composable",
            name8 = "A layout composable that places its children in a vertical sequence."
        )
    }
}