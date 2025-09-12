package com.undergroundevo.feature.movie_list.api.mapper

import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.feature.movie_list.api.ui.item.FilmListRecycleViewItem

/**
 * Интерфейс-маппер, определяющий контракт для преобразования доменных данных
 * в список элементов, пригодных для отображения в [RecyclerView].
 */
interface FilmListRecycleViewMapper {
    /**
     * Преобразует доменные данные в список элементов для [RecyclerView].
     *
     * @param genresHeader Заголовок для списка жанров (например, "Жанры").
     * @param genres Список всех доступных жанров.
     * @param selectedGenre Выбранный в данный момент жанр. Может быть null.
     * @param filmHeader Заголовок для списка фильмов (например, "Фильмы").
     * @param films Список фильмов, которые необходимо отобразить. Может быть null.
     * @return Список объектов [FilmListRecycleViewItem], готовых для отображения.
     */
    fun map(
        genresHeader: String,
        genres: List<String>,
        selectedGenre: String?,
        filmHeader: String,
        films: List<Film>?,
    ): List<FilmListRecycleViewItem>
}