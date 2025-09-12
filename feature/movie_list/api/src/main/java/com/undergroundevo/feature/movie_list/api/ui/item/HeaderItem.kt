package com.undergroundevo.feature.movie_list.api.ui.item

/**
 * Элемент UI, представляющий заголовок раздела (например, "Фильмы" или "Жанры").
 *
 * @param title Текст заголовка.
 */
data class HeaderItem(
    val title: String
) : FilmListRecycleViewItem {
    /**
     * Заголовок используется как уникальный ID.
     */
    override val itemId: String = "title-$title"
}
