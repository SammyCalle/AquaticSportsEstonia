package com.example.aquaticsportsestonia.ui.components

import android.R.color.white
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aquaticsportsestonia.R
import com.example.aquaticsportsestonia.ui.theme.AquaticSportsEstoniaTheme

@Composable
fun SportsElement(
    text : String
) {
    Column(
        modifier = Modifier
            .width(200.dp)
            .padding(4.dp)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background),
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
@Preview(showBackground = true)
fun SportSElementPreview() {
    AquaticSportsEstoniaTheme {
        SportsElement(
            text = "Sport Water"
        )
    }
}