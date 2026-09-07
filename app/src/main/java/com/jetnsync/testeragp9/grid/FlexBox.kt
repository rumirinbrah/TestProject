package com.jetnsync.testeragp9.grid

import android.nfc.Tag
import android.view.RoundedCorner
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalFlexBoxApi
import androidx.compose.foundation.layout.FlexAlignContent
import androidx.compose.foundation.layout.FlexAlignItems
import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexDirection
import androidx.compose.foundation.layout.FlexJustifyContent
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices.NEXUS_5
import androidx.compose.ui.tooling.preview.Devices.TABLET
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import com.jetnsync.testeragp9.R
import com.jetnsync.testeragp9.ui.theme.TesterAGP9Theme

@OptIn(ExperimentalFlexBoxApi::class)
@Composable
fun FlexTest(
    modifier: Modifier = Modifier
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        FlexBox(
            modifier = Modifier.background(Color.Gray.copy(0.5f)) ,
            config = {
                direction(FlexDirection.Row)
                justifyContent(FlexJustifyContent.Center)
                //wrap for overflow
                wrap(FlexWrap.Wrap)
                gap(8.dp)
            }
        ) {
            TextChip(
                modifier = Modifier.flex {
                    grow(1f)
                } ,
                "Item 1" ,
            )
            TextChip(
                modifier = Modifier
//                    .width(120.dp)
                    .flex {
                        shrink(1f)
//                        basis(120.dp)
                    },
                "Item 2" ,
            )
            TextChip(
                modifier = Modifier ,
                "Item 3" ,
            )
            TextChip(
                modifier = Modifier ,
                "Item 4" ,
            )
            TextChip(
                modifier = Modifier
                    .flex {
                        
                    },
                "Item 5" ,
            )
        }
    }
}

@Composable
fun TextChip(
    modifier: Modifier = Modifier ,
    text: String = "Item" ,
    color: Color = Color.White
) {
    Box(
        modifier
            .clip(RoundedCornerShape(20.dp))
            .background(color)
            .padding(16.dp) ,
        contentAlignment = Alignment.Center
    ) {
        Text(
            text ,
            fontWeight = FontWeight.Black
        )
    }
}

@OptIn(ExperimentalFlexBoxApi::class)
@Composable
fun TagCloud() {
    val tags = listOf(
        "Kotlin" ,
        "Jetpack Compose" ,
        "Android" ,
        "Coroutines" ,
        "Flow" ,
        "Room" ,
        "Retrofit" ,
        "KMP" ,
        "Material 3" ,
        "Firebase" ,
        "Gradle" ,
        "Hilt" ,
        "Clean Architecture"
    )

    FlexBox(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primaryContainer ,
                MaterialTheme.shapes.large
            )
            .padding(16.dp) ,
        config = {
            direction(FlexDirection.Row)
            wrap(FlexWrap.Wrap)
            gap(8.dp)
        }
    ) {
        tags.forEach {
            TextChip(text = it)
        }
    }
}

@OptIn(ExperimentalFlexBoxApi::class)
@Composable
fun ProfileHeader(
    modifier: Modifier = Modifier
) {
    Box(
        Modifier.fillMaxSize() ,
        contentAlignment = Alignment.Center
    ) {
        FlexBox(
            Modifier
                .fillMaxWidth(1f)
                .background(
                    Color.Gray.copy(0.2f) ,
                    MaterialTheme.shapes.medium
                )
                .padding(8.dp) ,
            config = {
                gap(8.dp)
                wrap(FlexWrap.Wrap)
                direction(FlexDirection.Row)
                alignItems(FlexAlignItems.Center)
            }
        ) {
            TextChip(
                text = "ARR☁️"
            )

            TextChip(
                modifier = Modifier.flex {
                    grow(1f)
                } ,
                text = "Atharva P \nNew💫"
            )

            TextChip(
                text = "Android📱"
            )
        }
    }
}

@OptIn(ExperimentalFlexBoxApi::class)
@Composable
fun MusicPlayer() {

    Box(
        Modifier.fillMaxSize() ,
        contentAlignment = Alignment.Center
    ) {

        FlexBox(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF1E1E1E))
                .padding(12.dp) ,
            config = {
                direction(FlexDirection.Row)
                alignItems(FlexAlignItems.Center)
                gap(12.dp)

            }
        ) {

            // Album art
            Box(
                modifier = Modifier
//                    .size(56.dp)
                    .flex {
                        shrink(1f)
                        basis(56.dp)
                    }
                    .widthIn(min = 20.dp, max= 56.dp)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.DarkGray)
            ) {
//                Image(
//                    painter = painterResource(R.drawable.album) ,
//                    contentDescription = "" ,
//                    modifier = Modifier.fillMaxSize() ,
//                    contentScale = ContentScale.Crop
//                )
            }

            // Song information
            Column(
                modifier = Modifier.flex {
                    grow(1f)
                    shrink(3f)
                }
            ) {
                Text(
                    text = "I Really Really Love This Song" ,
                    color = Color.White ,
                    fontWeight = FontWeight.Bold ,
                    maxLines = 1 ,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "Lovely Artist" ,
                    color = Color.Gray ,
                    maxLines = 1
                )
            }

            // Controls
            IconButton(onClick = {}) {
                androidx.compose.material3.Icon(
                    painter = painterResource(R.drawable.baseline_skip_previous_24) ,
                    contentDescription = "Previous" ,
                    tint = Color.White
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.baseline_play_arrow_24) ,
                    contentDescription = "Play" ,
                    tint = Color.White
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.outline_skip_next_24) ,
                    contentDescription = "Next" ,
                    tint = Color.White
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.outline_more_vert_24) ,
                    contentDescription = "More" ,
                    tint = Color.White
                )
            }
        }
    }

}


@Preview(
    showBackground = true ,
    name = "Mobile"
//    widthDp = 200
)
@Composable
private fun FlexPrev() {
    TesterAGP9Theme() {
        Box(
            Modifier.fillMaxSize()
        ) {
//            TagCloud()
            FlexTest()
//            ProfileHeader()
//            MusicPlayer()

        }

    }

}

@Preview(
    showBackground = true ,
    name = "Small Mobile",
    widthDp = 300
)
@Composable
private fun FlexPrevSmall() {
    TesterAGP9Theme() {
        Box(
            Modifier.fillMaxSize()
        ) {
//            TagCloud()
//            FlexTest()
//            ProfileHeader()
            MusicPlayer()

        }

    }

}

@Preview(
    showBackground = true ,
    device = TABLET
)
@Composable
private fun FlexPrevTab() {
    TesterAGP9Theme() {
        Box(
            Modifier.fillMaxSize()
        ) {
//            TagCloud()
//            FlexTest()
//            ProfileHeader()
            MusicPlayer()

        }
    }
}



