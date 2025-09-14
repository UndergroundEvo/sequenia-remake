package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun FilmName(
    name : String,
    modifier: Modifier = Modifier
){
    Text(
        modifier = modifier,
        text = name,
        fontSize = 26.sp,
        fontWeight = FontWeight.Bold,
    )
}