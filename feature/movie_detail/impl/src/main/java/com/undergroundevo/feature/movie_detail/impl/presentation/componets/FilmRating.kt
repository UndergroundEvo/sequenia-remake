package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.undergroundevo.core.ui.R
import java.util.Locale

@Composable
fun FilmRating(
    rating: Double,
    modifier: Modifier = Modifier
){
    if (rating>0){
        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = String.format(Locale.US, "%.1f", rating),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.main_app_color)
            )

            Spacer(modifier = modifier.width(8.dp))

            Text(
                text = stringResource(R.string.kinopoisk),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.main_app_color)
            )
        }
    } else {
        Text(
            modifier = modifier,
            text = stringResource(R.string.no_rating),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.main_app_color)
        )
    }
}