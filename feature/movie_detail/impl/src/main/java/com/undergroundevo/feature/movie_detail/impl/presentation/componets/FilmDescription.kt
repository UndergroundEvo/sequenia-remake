package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

@Composable
fun FilmDescription(
    description: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = description,
        fontSize = 14.sp,
        lineHeight = 1.6.em,
        modifier = modifier,
    )
}