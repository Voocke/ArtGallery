package com.example.artgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artgallery.ui.theme.ArtGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtGalleryTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ArtGalleryLayout()
                }
            }
        }
    }
}

@Composable
fun ArtGalleryLayout(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .statusBarsPadding()
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ShowImage(
            image = R.drawable.tower_in_konstantinopil
        )
        Spacer(
            Modifier.height(20.dp)
        )
        ShowDescription(
            title = "View of the Leander Tower in Constantinople",
            year = "1848"
        )
        Spacer(
            Modifier.height(20.dp)
        )
        ButtonsNavigation()

    }
}

@Composable
fun ShowImage(modifier: Modifier = Modifier, image: Int) {
    Surface(
        color = Color.DarkGray,
        modifier = modifier
            .background(Color.DarkGray)
            .fillMaxWidth(0.85f)
            .fillMaxHeight(0.55f)
            .border(border = BorderStroke(width = 2.dp, color = Color.Black ))
            .padding(20.dp)

    ) {
        Image(painter = painterResource(image), "")
    }
}

@Composable
fun ShowDescription(modifier: Modifier = Modifier, title: String, year: String) {
    Column(
        modifier = modifier
        .fillMaxWidth(0.8f),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title)
        Spacer(Modifier.height(20.dp))
        Text(year)
    }
}

@Composable
fun ButtonsNavigation(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
        .fillMaxWidth()
        .wrapContentWidth(Alignment.CenterHorizontally)
    ) {
        Button(onClick = {}, ) {
            Text("Previous")
        }
        Spacer(Modifier.width(60.dp))
        Button(onClick = {}, ) {
            Text("Next")
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArtGalleryTheme {
        ArtGalleryLayout()
    }
}