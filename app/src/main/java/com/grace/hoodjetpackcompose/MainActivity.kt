package com.grace.hoodjetpackcompose

import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import coil.compose.AsyncImage
import com.grace.hoodjetpackcompose.ui.theme.HoodJetpackComposeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            HoodJetpackComposeTheme {
                MyScreen()
            }
        }
    }
}

@Composable
fun MyScreen() {

    val context = LocalContext.current

    // VIDEO URL
    val videoUrl =
        "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Surface(
            tonalElevation = 5.dp,
            shadowElevation = 5.dp,
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // IMAGE
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                    contentDescription = "Nature Image",

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),

                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(20.dp))

                // VIDEO
                AndroidView(
                    factory = {
                        VideoView(it).apply {
                            setVideoURI(Uri.parse(videoUrl))
                            start()
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // TEXT PARAGRAPH
                Text(
                    text = "This beautiful scenery shows the peaceful environment of nature. " +
                            "The video below demonstrates moving visuals that relate closely " +
                            "to the displayed image and creates an attractive multimedia experience.",

                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(20.dp))

                // BUTTONS
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Button(
                        onClick = { }
                    ) {
                        Text(text = "Exit Screen")
                    }

                    Button(
                        onClick = { }
                    ) {
                        Text(text = "Export Details")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyScreenPreview() {
    HoodJetpackComposeTheme {
        MyScreen()
    }
}