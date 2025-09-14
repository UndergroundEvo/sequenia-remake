package com.undergroundevo.feature.movie_detail.impl.presentation.componets

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import com.undergroundevo.feature.movie_detail.impl.R

/**
 * Composable-функция для отображения центрально-выровненной верхней панели экрана.
 *
 * @param title Заголовок, который будет отображаться в центре TopAppBar.
 * @param onBackClick Лямбда-функция, которая будет вызвана при нажатии на кнопку "Назад".
 * @param modifier Модификатор для настройки внешнего вида Composable.
 * @param scrollBehavior Поведение прокрутки, определяющее, как панель должна реагировать на прокрутку.
 * По умолчанию используется [TopAppBarDefaults.exitUntilCollapsedScrollBehavior].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDetailTopAppBar(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    scrollBehavior: TopAppBarScrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        scrollBehavior = scrollBehavior,
        title = {
            Text(
                text = title,
                color = colorResource(com.undergroundevo.core.ui.R.color.white_color)
            )
        },
        colors = TopAppBarDefaults.topAppBarColors().copy(
            containerColor = colorResource(com.undergroundevo.core.ui.R.color.main_app_color),
            scrolledContainerColor = colorResource(com.undergroundevo.core.ui.R.color.main_app_color),
        ),
        navigationIcon = {
            IconButton(onClick = { onBackClick() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.film_detail_back_button_description),
                    tint = colorResource(com.undergroundevo.core.ui.R.color.white_color)
                 )
            }
        }
    )
}