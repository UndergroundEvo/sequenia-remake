package com.undergroundevo.feature.movie_list.impl.module

import com.undergroundevo.feature.movie_list.api.usecase.GetListFilmsUseCase
import com.undergroundevo.feature.movie_list.impl.presentation.viewmodel.FilmListViewmodel
import com.undergroundevo.feature.movie_list.impl.usecase.GetListFilmsUseCaseImpl
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Koin-модуль, предоставляющий зависимости для функциональности списка фильмов.
 *
 * @see GetListFilmsUseCase
 * @see FilmListViewmodel
 */
val featureMovieListModule = module {
    /**
     * Определяет синглтон для [GetListFilmsUseCase].
     */
    single<GetListFilmsUseCase> { GetListFilmsUseCaseImpl(get()) }

    /**
     * Определяет фабрику для [FilmListViewmodel].
     */
    viewModel { FilmListViewmodel(get()) }
}