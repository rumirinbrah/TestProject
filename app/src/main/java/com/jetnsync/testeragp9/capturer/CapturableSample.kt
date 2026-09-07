package com.jetnsync.testeragp9.capturer

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.ui.theme.TesterAGP9Theme
import kotlinx.coroutines.launch

@Composable
fun CapturableSample(
    modifier: Modifier = Modifier
) {
    var image by remember() {
        mutableStateOf<ImageBitmap?>(null)
    }
    val renderer = rememberScreenRenderer()
    val scope = rememberCoroutineScope()

    Box(
        Modifier.fillMaxSize()
    ) {

        Column(
            modifier
                .renderable(renderer)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
            ,
            horizontalAlignment = Alignment.CenterHorizontally ,
            //        verticalArrangement = Arrangement.Center
        ) {
            Text("Hello Mom!")
            Text(
                "This is a cool receipt" ,
                color = Color.Red
            )
            Button(
                onClick = {
                    scope.launch {
                        image = renderer.justDoIt()
                    }
                }
            ) {
                Text("Spank me!")
            }
            Box(
                Modifier
                    .width(100.dp)
                    .height(50.dp)
                    .background(Color.Yellow)
            ) {

            }
            LazyColumn(
                Modifier.fillMaxWidth()
            ) {
                items(50){
                    Text("Item $it" , modifier = Modifier.padding(vertical = 8.dp))
                }
            }
        }
        AnimatedVisibility(image != null) {
            Column(
                Modifier
                    .fillMaxSize()
                    .background(Color.Gray.copy(0.5f))
                    .padding(20.dp) ,
                horizontalAlignment = Alignment.CenterHorizontally ,
                verticalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        image = null
                    }
                ) {
                    Text("Close")
                }
                image?.let {
                    Image(
                        bitmap = it,
                        contentDescription = "",
                        modifier = Modifier
                            .fillMaxSize()
                    )
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
private fun PrevIg() {
    TesterAGP9Theme() {
        CapturableSample()
    }
}

