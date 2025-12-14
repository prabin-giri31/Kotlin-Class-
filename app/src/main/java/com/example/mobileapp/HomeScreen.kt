package com.example.mobileapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobileapp.ui.theme.Blue
import com.example.mobileapp.ui.theme.White

@Composable
fun HomeScreen() {
    val images= listOf(
        R.drawable.wallpaper,
        R.drawable.background,
        R.drawable.introduction,
        R.drawable.latest,
        R.drawable.profile,
        R.drawable.wallpaper,


    )

    val names=listOf(
        "Wallpaper",
        "Background",
        "Introduction",
        "Lastest",
        "Profile",
        "Wallpaper 2",


    )

    LazyColumn(
        modifier = Modifier.fillMaxSize()
            .background(White)
    ) {
        item {

                Row {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},

                        leadingIcon = {
                            Icon(
                                painter = painterResource(R.drawable.baseline_search_24),
                                contentDescription = null
                            )
                        },

                        placeholder = {
                            Text("Search Skill")
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 15.dp, vertical = 20.dp),

                        shape = RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = White
                        )
                    )
                }

            Image(
                painter = painterResource(R.drawable.banner),
                null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth()
                    .padding(10.dp)

            )

            Column(
                modifier = Modifier.padding(10.dp)
            ) {
                Text("Featured Items")
            }

            LazyRow(

            ) {


                    items(images.size) {index->
                        Column(
                            modifier = Modifier
                                .padding(10.dp)
                        ) {

                            Image(
                                painter = painterResource(images[index]),
                                null,
                                modifier = Modifier
                                    .size(70.dp)
                                    .padding(end = 10.dp)
                            )
                            Text(names[index])
                        }
                    }

            }






        }
    }
}

@Preview
@Composable

fun Home(){
    HomeScreen()
}