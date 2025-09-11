package com.undergroundevo.core.domain.repository

import com.undergroundevo.core.domain.models.Film

/**
 * Интерфейс, определяющий контракт для репозитория фильмов.
 *
 */
interface FilmsRepository {

    /**
     * Асинхронно получает список фильмов.
     *
     * @return Список объектов [Film].
     */
    suspend fun getListFilms(): List<Film>
}