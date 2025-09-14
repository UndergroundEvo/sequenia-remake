package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.undergroundevo.core.domain.models.Film

/**
 * Composable-функция для отображения экрана с подробной информацией о фильме.
 *
 * Экран включает в себя верхнюю панель (TopAppBar) с возможностью сворачивания
 * и требуемое описание фильма
 *
 * @param film Объект [Film] с данными для отображения.
 * @param onBackClick Лямбда-функция, вызываемая при нажатии на кнопку "Назад"
 * в TopAppBar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDetailScreen(
    film: Film?,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            FilmDetailTopAppBar(
                title = film?.name ?: "",
                onBackClick = { onBackClick() },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { paddingValues ->
        film?.let { film ->
            Column(
                modifier = modifier
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                FilmPoster(film = film)

                Spacer(modifier = modifier.height(24.dp))

                FilmName(film.localizedName)

                Spacer(modifier = modifier.height(8.dp))

                FilmGenresYear(
                    listGenres = film.genres,
                    year = film.year,
                )

                Spacer(modifier = modifier.height(10.dp))

                FilmRating(film.rating)

                Spacer(modifier = modifier.height(14.dp))

                FilmDescription(film.description)
            }
        }
    }
}