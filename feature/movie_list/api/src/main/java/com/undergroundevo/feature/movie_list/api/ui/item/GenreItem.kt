package com.undergroundevo.feature.movie_list.api.ui.item

/**
 * Элемент UI, представляющий жанр.
 *
 * @param genre Название жанра.
 * @param selected Указывает, выбран ли данный жанр.
 */
data class GenreItem(
    val genre: String,
    val selected: Boolean,
) : FilmListRecycleViewItem {
    /**
     * Название жанра используется как уникальный ID.
     */
    override val itemId: String = "genre-$genre"
}
