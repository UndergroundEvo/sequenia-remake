package com.undergroundevo.core.data.repository

import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.domain.repository.FilmsRepository
import com.undergroundevo.source.network.api.repository.NetworkFilmsRepository

class FilmsRepositoryImpl(
    private val networkFilmsRepository: NetworkFilmsRepository
) : FilmsRepository {
    override suspend fun getListFilms(): List<Film> = networkFilmsRepository.getFilmList().map { it.toDomain() }
}