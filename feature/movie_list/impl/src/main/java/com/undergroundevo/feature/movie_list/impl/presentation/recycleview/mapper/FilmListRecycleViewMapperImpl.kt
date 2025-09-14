package com.undergroundevo.feature.movie_list.impl.presentation.recycleview.mapper

import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.feature.movie_list.api.mapper.FilmListRecycleViewMapper
import com.undergroundevo.feature.movie_list.api.ui.item.FilmItem
import com.undergroundevo.feature.movie_list.api.ui.item.FilmListRecycleViewItem
import com.undergroundevo.feature.movie_list.api.ui.item.GenreItem
import com.undergroundevo.feature.movie_list.api.ui.item.HeaderItem

/**
 * Реализация маппера для преобразования данных фильмов и жанров в список элементов [FilmListRecycleViewItem] для отображения в RecyclerView.
 *
 * Этот класс использует функциональный подход Kotlin для эффективного построения списка.
 * @see com.undergroundevo.feature.movie_list.api.mapper.FilmListRecycleViewMapper
 */
class FilmListRecycleViewMapperImpl() : FilmListRecycleViewMapper {

    /**
     * Преобразует исходные данные о фильмах и жанрах в список элементов UI.
     *
     * Метод создает упорядоченный список, включающий заголовки, элементы жанров и элементы фильмов.
     *
     * @param genresHeader Заголовок для списка жанров.
     * @param genres Список доступных жанров.
     * @param selectedGenre Выбранный в данный момент жанр, может быть `null`.
     * @param filmHeader Заголовок для списка фильмов.
     * @param films Список фильмов, может быть `null`.
     * @return Неизменяемый список [FilmListRecycleViewItem], готовый для отображения в адаптере RecyclerView.
     */
    override fun map(
        genresHeader: String,
        genres: List<String>,
        selectedGenre: String?,
        filmHeader: String,
        films: List<Film>?
    ): List<FilmListRecycleViewItem> = buildList {
        add(HeaderItem(genresHeader))
        addAll(genres.map { genre ->
            GenreItem(
                genre = genre,
                selected = genre.equals(other = selectedGenre, ignoreCase = true)
            )
        })

        add(HeaderItem(filmHeader))

        films?.let { filmList ->
            addAll(filmList.map(::FilmItem))
        }
    }
}