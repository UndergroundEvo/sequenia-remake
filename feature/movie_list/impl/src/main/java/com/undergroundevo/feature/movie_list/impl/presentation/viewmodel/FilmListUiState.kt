package com.undergroundevo.feature.movie_list.impl.presentation.viewmodel

import com.undergroundevo.core.domain.models.Film

/**
 * Герметичный (sealed) интерфейс, представляющий все возможные состояния UI
 * экрана со списком фильмов.
 */
sealed interface FilmListUiState {

    /**
     * Состояние, указывающее на загрузку данных.
     */
    data object Loading : FilmListUiState

    /**
     * Состояние успешной загрузки данных.
     *
     * @property films Список объектов [Film] для отображения. Может быть null,
     * если фильмы не найдены.
     * @property selectedGenre Текущий выбранный жанр. Может быть null.
     */
    data class Success(
        val films: List<Film>? = null,
        val selectedGenre: String? = null,
    ) : FilmListUiState

    /**
     * Состояние ошибки.
     *
     * @property message Сообщение об ошибке, которое можно отобразить пользователю.
     */
    data class Error(val message: String) : FilmListUiState
}