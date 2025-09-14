package com.undergroundevo.core.data.module

import com.undergroundevo.core.data.repository.FilmsRepositoryImpl
import com.undergroundevo.core.domain.repository.FilmsRepository
import org.koin.dsl.module

/**
 * Koin, предоставляющий зависимости, связанные с data слоем
 */
val dataModule = module {

    /**
     * Определяет синглтон для [FilmsRepository].
     *
     * @param FilmsRepositoryImpl Конкретная реализация репозитория,
     * которая будет предоставлена как [FilmsRepository].
     *
     * @return Единый экземпляр [FilmsRepository] для всего приложения.
     */
    single<FilmsRepository> { FilmsRepositoryImpl(get()) }
}