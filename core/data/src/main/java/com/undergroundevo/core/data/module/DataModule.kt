package com.undergroundevo.core.data.module

import com.undergroundevo.core.data.repository.FilmsRepositoryImpl
import com.undergroundevo.core.domain.repository.FilmsRepository
import org.koin.dsl.module

val dataModule = module {
    single<FilmsRepository> { FilmsRepositoryImpl(get()) }
}