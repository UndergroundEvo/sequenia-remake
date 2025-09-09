package com.undergroundevo.feature.movie_list.impl.usecase

import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.domain.repository.FilmsRepository
import com.undergroundevo.feature.movie_list.api.usecase.GetListFilmsUseCase

class GetListFilmsUseCaseImpl(
    private val filmsRepository: FilmsRepository
) : GetListFilmsUseCase {
    override suspend fun getListFilms(): List<Film> = filmsRepository.getListFilms()
}