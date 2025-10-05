package com.example.aquaticsportsestonia.ui.singlecity

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.example.aquaticsportsestonia.sealed.UiState
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun SingleCityScreen(
    cityName: String?,
    cityImageUrl: String?,
    listOfSports: List<Int>?,
    modifier: Modifier,
    viewModel: SingleCityViewModel
) {

    val decodedImageUrl = cityImageUrl?.let { url ->
        try {
            URLDecoder.decode(url, StandardCharsets.UTF_8.toString())
        } catch (e: Exception) {
            cityImageUrl
        }
    }
    listOfSports
    LaunchedEffect(key1 = Unit) {
        viewModel.fetchSportsById(listOfSports ?: emptyList())
    }

    val sportsByIdState by viewModel.sportsByIdState.collectAsState()

    Column(modifier = modifier.fillMaxHeight()) {
        AsyncImage(
            model = decodedImageUrl,
            contentDescription = cityName,
            contentScale = ContentScale.Fit,
            modifier = modifier
                .fillMaxWidth()
                .fillMaxHeight(0.25f),
        )

        Spacer(modifier = Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.25f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = cityName!!,
                overflow = TextOverflow.Ellipsis,
                maxLines = 5
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(1f)
        ) {
            when(val currentState = sportsByIdState) {
                is UiState.Loading -> {}
                is UiState.Error -> {}
                is UiState.Success -> {
                    val sportListById = currentState.data
                    sportListById.forEach { it ->
                        item {
                            AsyncImage(
                                model = it.image_url,
                                contentDescription = it.sport
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun SingleCityScrenDesign() {
    Column {
        Image(
            painter = painterResource(id = R.drawable.star_on),
            contentDescription = "Something",
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.25f),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.25f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum.",
                overflow = TextOverflow.Ellipsis,
                maxLines = 5
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
        ) {
            items(10) {
                Image(
                    painter = painterResource(id = R.drawable.star_on),
                    contentDescription = "Something"
                )
            }
        }
    }
}