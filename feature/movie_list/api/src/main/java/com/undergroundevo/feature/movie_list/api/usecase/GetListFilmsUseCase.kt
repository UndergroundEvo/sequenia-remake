package com.undergroundevo.feature.movie_list.api.usecase

import com.undergroundevo.core.domain.models.Film

/**
 * Интерфейс, определяющий контракт для получения списка фильмов.
 */
interface GetListFilmsUseCase {
    /**
     * Асинхронно получает список фильмов.
     *
     * @return Список объектов [Film].
     */
    suspend fun getListFilms() : List<Film>
}