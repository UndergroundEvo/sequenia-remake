package com.undergroundevo.feature.movie_list.api.ui.listener

import com.undergroundevo.core.domain.models.Film

/**
 * @param FilmListListener Интерфейс для обработки событий кликов по элементам списка.
 */
interface FilmListListener {
    /**
     * Вызывается при клике на фильм.
     * @param film Объект фильма, на который был совершён клик.
     */
    fun onFilmClicked(film: Film)

    /**
     * Вызывается при выборе жанра.
     * @param genre Объект жанра, который был выбран.
     */
    fun onGenreSelected(genre: String)
}