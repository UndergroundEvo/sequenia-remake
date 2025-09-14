package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.ui.R
import java.util.Locale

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
                Box(
                    modifier = modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ){
                    AsyncImage(
                        modifier = Modifier.height(204.dp),
                        model = film.imageUrl,
                        contentDescription = film.localizedName,
                        error = painterResource(R.drawable.film_placeholder),
                        placeholder = painterResource(R.drawable.film_placeholder),
                    )
                }

                Spacer(modifier = modifier.height(24.dp))

                Text(
                    text = film.localizedName,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                )

                Spacer(modifier = modifier.height(8.dp))

                Text(
                    text = buildAnnotatedString {
                        append(film.genres.joinToString(", "))
                        if (film.genres.isNotEmpty()) append(", ")
                        append("${film.year} ")
                        append(stringResource(R.string.year_word))
                    },
                    color = colorResource(R.color.text_color_secondary),
                    fontSize = 16.sp
                )

                Spacer(modifier = modifier.height(10.dp))

                if (film.rating>0){
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = String.format(Locale.US, "%.1f", film.rating),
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
                        text = stringResource(R.string.no_rating),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.main_app_color)
                    )
                }



                Spacer(modifier = modifier.height(14.dp))

                Text(
                    text = film.description,
                    fontSize = 14.sp,
                    lineHeight = 1.6.em,
                )
            }
        }
    }
}