package com.example.mobileapp
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
@Preview
fun SpotifyBody() {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(color = Color.Black),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Recently played",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    painter = painterResource(R.drawable.outline_add_24),
                    null
                )
                Icon(
                    painter = painterResource(R.drawable.outline_autoplay_24),
                    null
                )
                Icon(
                    painter = painterResource(R.drawable.baseline_settings_24),
                    null
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {Column() {
                Image(
                    painter = painterResource(R.drawable.wallpaper),
                    null,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(80.dp)
                        .clip(shape = CircleShape),
                    contentScale = ContentScale.Crop
                )
                Text("Lana Del Rey", color = Color.White)
            }
                Column() {
                    Image(
                        painter = painterResource(R.drawable.wallpaper),
                        null,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(80.dp)
                            .clip(shape = CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Text("Marvin Gaye", color = Color.White)
                }
            }
//
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    painter = painterResource(R.drawable.wallpaper),
                    null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(shape = RectangleShape),
                    contentScale = ContentScale.Crop
                )
                Text("Your 2021 in review", color = Color.White, fontSize = 20.sp)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Image(
                    painter = painterResource(R.drawable.wallpaper),
                    null,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(shape = RectangleShape),
                    contentScale = ContentScale.Crop
                )
                Image(
                    painter = painterResource(R.drawable.wallpaper),
                    null,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(shape = RectangleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Row (
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment= Alignment.CenterVertically,
                horizontalArrangement= Arrangement.SpaceAround)
            {
                Text("Your Top Songs 2021", color = Color.White)
                Text("Your Artists Revealed", color = Color.White)
            }
            Row {
                Text("Editor's picks", fontSize = 30.sp , color = Color.White)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Image(
                    painter = painterResource(R.drawable.wallpaper),
                    null,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(shape = RectangleShape),
                    contentScale = ContentScale.Crop
                )
                Image(
                    painter = painterResource(R.drawable.wallpaper),
                    null,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(shape = RectangleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Row (
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment= Alignment.CenterVertically,
                horizontalArrangement= Arrangement.SpaceAround)
            {
                Text("Ed Shreeran, Big Sean,", color = Color.White)
                Text("Mitski, Tame Impala,", color = Color.White)
            }
            Row (
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment= Alignment.CenterVertically,
                horizontalArrangement= Arrangement.SpaceAround)
            {
                Text("Juice WRLD, Post Malone", color = Color.White)
                Text("Glass Animals, Charli XCX", color = Color.White)
            }
        }
    }
}