package com.undergroundevo.source.network.api.repository

import com.undergroundevo.source.network.api.models.FilmDto

/**
 * [NetworkFilmsRepository] - абстракция для удаленного получения информации о фильмах,
 *
 * Представляет собой контракт на создания NetworkFilmsRepository для представление удаленного источника данных
 */
interface NetworkFilmsRepository {
    /**
     * Получает ответ содержащий список фильмов
     *
     * @return List<[FilmDto]> Список фильмов
     */
    suspend fun getFilmList() : List<FilmDto>
}