package com.undergroundevo.feature.movie_list.impl.module

import com.undergroundevo.feature.movie_list.api.usecase.GetListFilmsUseCase
import com.undergroundevo.feature.movie_list.impl.usecase.GetListFilmsUseCaseImpl
import org.koin.dsl.module

val featureMovieListModule = module {
    single<GetListFilmsUseCase> { GetListFilmsUseCaseImpl(get()) }
}