package com.example.mobileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalMapOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mobileapp.ui.theme.MobileAppTheme

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileBody()

        }
    }
}

@Composable
@Preview
fun ProfileBody() {
    val annotatedText = buildAnnotatedString {
//        append("Hello ")

        withStyle(style = SpanStyle(color = Color.Black, fontWeight = FontWeight.Bold)) {
            append("Username")
        }

//        append(" Compose!")
    }

    Scaffold { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues=paddingValues)
        )
        {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            )
            {
                Icon(
                    painter = painterResource(R.drawable.baseline_arrow_back_24),
                    contentDescription = null
                )
                Text(text="prabin238")
                Icon(
                    painter = painterResource(R.drawable.baseline_more_horiz_24),
                    contentDescription = null
                )

            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Image(
                    painter = painterResource(R.drawable.wallpaper),
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(shape = CircleShape),
                    contentScale = ContentScale.Crop
                )
                Column(verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally

                ){
                    Text(text = "10.k")
                Text(text = "Posts")
                }
                Column(verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "105")
                    Text(text = "followers")
                }
                Column(verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "98")
                    Text(text = "Following")
                }

            }
            Column(
                modifier = Modifier
                    .padding(10.dp)
            ) {

                Text(annotatedText)
                Text(text = "Lorem ipsum dolor sit, consectetur adipiscing elit,sed")
                Text(text = "do elusmod tempor incididunt #hashtang")
                Text(text = "Link goes here")
            }
            Button(onClick = {},
                modifier = Modifier
                    .fillMaxWidth(),
                    shape = RoundedCornerShape(5.dp)
                ) {
                Text(text = "Button")
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                 Button(onClick = {},
                     shape = RoundedCornerShape(5.dp)) {
                    Text(text = "Follow")
                }
                OutlinedButton({},
                    shape = RoundedCornerShape(5.dp)
                ) {

                    Text(text = "Messsage")
                }
                OutlinedButton({},
                    shape = RoundedCornerShape(5.dp)) {
                    Text(text = "Email")
                }
                OutlinedButton ({},
                    shape = RoundedCornerShape(5.dp)) {
                    Icon(
                        painter = painterResource(R.drawable.outline_arrow_drop_down_24),
                        contentDescription = null
                    )
                }

            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,

            ) {
                Column() {
                    Image(
                        painter = painterResource(R.drawable.wallpaper),
                        contentDescription = null,
                                modifier = Modifier
                                .size(70.dp)
                            .clip(shape = CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Text(text = "Story 1")
                }
                Column() {
                    Image(
                        painter = painterResource(R.drawable.wallpaper),
                        contentDescription = null,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(shape = CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Text(text = "Story 2")
                }
                Column() {
                    Image(
                        painter = painterResource(R.drawable.wallpaper),
                        contentDescription = null,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(shape = CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Text(text = "Story 3")
                }
                Column() {
                    Image(
                        painter = painterResource(R.drawable.wallpaper),
                        contentDescription = null,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(shape = CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Text(text = "Story 4")
                }
                Column() {
                    Image(
                        painter = painterResource(R.drawable.wallpaper),
                        contentDescription = null,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(shape = CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Text(text = "Story 5")
                }
            }
        }
    }
}

