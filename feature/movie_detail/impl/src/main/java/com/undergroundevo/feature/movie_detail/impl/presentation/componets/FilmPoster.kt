package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.ui.R


@Composable
fun FilmPoster(
    film: Film,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            modifier = Modifier
                .height(204.dp)
                .aspectRatio(132f / 201f)
                .clip(RoundedCornerShape(4.dp)),
            model = film.imageUrl,
            contentDescription = film.localizedName,
            error = painterResource(R.drawable.film_placeholder),
            placeholder = painterResource(R.drawable.film_placeholder),
            contentScale = ContentScale.Crop
        )
    }
}