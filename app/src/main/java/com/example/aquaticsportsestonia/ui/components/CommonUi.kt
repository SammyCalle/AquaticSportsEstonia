package com.example.aquaticsportsestonia.ui.components

import android.R.color.black
import android.R.color.white
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.colorSpace
import com.example.aquaticsportsestonia.R
import com.example.aquaticsportsestonia.ui.theme.AquaticSportsEstoniaTheme

@Composable
fun SportsElement(
    text: String,
    url: String
) {
    Column(
        modifier = Modifier
            .width(150.dp)
            .padding(4.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AsyncImage(
            model = url,
            contentDescription = stringResource(id = R.string.app_name),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .aspectRatio(1f)
                .size(
                    width = 4.dp, height = 4.dp
                )
                .clip(RoundedCornerShape(256.dp))
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        Text(
            text = text
        )
    }
}


@Composable
fun CityElement(
    modifier: Modifier = Modifier,
    text: String,
    url: String
) {
    Row(
        modifier =  modifier
            .padding(4.dp)
            .fillMaxWidth()
            .height(56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = url,
            contentScale = ContentScale.Crop,
            contentDescription = stringResource(id = R.string.app_name),
            modifier = Modifier
                .aspectRatio(1f)
                .size(
                    width = 4.dp, height = 4.dp
                )
                .clip(RoundedCornerShape(256.dp))
        )
        // Space between Image and Divider
        Spacer(modifier = Modifier.width(8.dp))

        // Your Divider
        Spacer(
            modifier = Modifier
                .width(1.dp)
                .background(color = colorResource(id = black))
                .fillMaxHeight(0.9f)
        )

        // Space between Divider and Text
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            modifier = Modifier.weight(1f)
                .align(Alignment.CenterVertically),
            text = text
        )
    }
}

