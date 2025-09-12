package com.undergroundevo.feature.movie_list.api.ui.item

import com.undergroundevo.core.domain.models.Film

/**
 * Элемент UI, представляющий отдельный фильм в списке.
 *
 * @param film Объект данных фильма.
 */
data class FilmItem(
    val film: Film
) : FilmListRecycleViewItem {
    /**
     * Уникальный ID фильма используется в качестве идентификатора элемента.
     */
    override val itemId: String = film.id.toString()
}
