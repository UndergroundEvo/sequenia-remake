package com.undergroundevo.feature.movie_list.impl.usecase

import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.domain.repository.FilmsRepository
import com.undergroundevo.feature.movie_list.api.usecase.GetListFilmsUseCase

/**
 * Реализация [GetListFilmsUseCase], которая получает список фильмов из репозитория.
 *
 * @property filmsRepository Репозиторий фильмов, который предоставляет доступ к данным.
 */
class GetListFilmsUseCaseImpl(
    private val filmsRepository: FilmsRepository
) : GetListFilmsUseCase {

    /**
     * Асинхронно получает список фильмов, делегируя вызов соответствующему
     * методу в [filmsRepository].
     *
     * @return Список объектов [Film].
     */
    override suspend fun getListFilms(): List<Film> = filmsRepository.getListFilms()
}