package com.undergroundevo.feature.movie_list.api.usecase

import com.undergroundevo.core.domain.models.Film

interface GetListFilmsUseCase {
    suspend fun getListFilms() : List<Film>
}