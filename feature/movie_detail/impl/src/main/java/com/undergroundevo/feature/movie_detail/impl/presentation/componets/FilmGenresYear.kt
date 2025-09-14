package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.sp
import com.undergroundevo.core.ui.R

@Composable
fun FilmGenresYear(
    listGenres: List<String>,
    year: Int,
    modifier: Modifier = Modifier
){
    Text(
        modifier = modifier,
        text = buildAnnotatedString {
            append(listGenres.joinToString(", "))
            if (listGenres.isNotEmpty()) append(", ")
            append("$year ")
            append(stringResource(R.string.year_word))
        },
        color = colorResource(R.color.text_color_secondary),
        fontSize = 16.sp
    )
}