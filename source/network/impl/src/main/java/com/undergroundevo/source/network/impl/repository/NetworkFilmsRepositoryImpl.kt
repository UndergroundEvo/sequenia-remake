package com.undergroundevo.source.network.impl.repository

import com.undergroundevo.source.network.api.models.FilmDto
import com.undergroundevo.source.network.api.repository.NetworkFilmsRepository
import com.undergroundevo.source.network.impl.service.FilmsService

/**
 * [NetworkFilmsRepositoryImpl] - реализация класса [NetworkFilmsRepository]
 *
 * @property service Экземпляр [FilmsService] для сетевых запросов retrofit.
 */
class NetworkFilmsRepositoryImpl(
    private val service: FilmsService
) : NetworkFilmsRepository {
    /**
     * Получает ответ содержащий список фильмов
     *
     * @return List<[FilmDto]> Список фильмов
     */
    override suspend fun getFilmList(): List<FilmDto> = service.getFilms().films
}