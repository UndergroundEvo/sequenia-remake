package com.undergroundevo.core.data.repository

import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.domain.repository.FilmsRepository
import com.undergroundevo.source.network.api.repository.NetworkFilmsRepository

/**
 * Реализация [FilmsRepository], которая получает список фильмов из сетевого источника.
 *
 * Этот класс действует как "прослойка" между источником данных (в данном случае, сетевым API)
 * и бизнес-логикой приложения. Он отвечает за получение данных, преобразование их из
 * DTO (Data Transfer Object) в доменные модели и предоставление их вышестоящим слоям.
 *
 * @property networkFilmsRepository Экземпляр [NetworkFilmsRepository], который
 * предоставляет доступ к данным через сеть.
 */
class FilmsRepositoryImpl(
    private val networkFilmsRepository: NetworkFilmsRepository
) : FilmsRepository {

    /**
     * Запрашивает список фильмов из сетевого источника.
     *
     * Вызывает метод `getFilmList()` у сетевого репозитория, а затем
     * использует функцию-расширение `toDomain()` для преобразования
     * полученных сетевых моделей (DTO) в доменные модели [Film].
     *
     * @return Список доменных моделей [Film].
     */
    override suspend fun getListFilms(): List<Film> = networkFilmsRepository.getFilmList().map { it.toDomain() }
}