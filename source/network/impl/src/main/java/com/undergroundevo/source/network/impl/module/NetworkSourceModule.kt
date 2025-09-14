package com.undergroundevo.source.network.impl.module

import com.undergroundevo.source.network.api.repository.NetworkFilmsRepository
import com.undergroundevo.source.network.impl.BuildConfig
import com.undergroundevo.source.network.impl.repository.NetworkFilmsRepositoryImpl
import com.undergroundevo.source.network.impl.service.FilmsService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Базовый URL для API.
 */
const val BASE_URL = "https://s3-eu-west-1.amazonaws.com"
/**
 * Таймаут для подключения в секундах.
 */
const val CONNECT_TIMEOUT = 20L
/**
 * Таймаут для чтения в секундах.
 */
const val READ_TIMEOUT = 40L
/**
 * Время жизни кэша в секундах.
 */
const val CACHE_AGE = 60

/**
 * Koin-модуль, предоставляющий зависимости для модуля :source:network.
 *
 * Этот модуль отвечает за настройку и предоставление всех необходимых компонентов для сетевых запросов:
 * - [Json] для сериализации и десериализации данных.
 * - [OkHttpClient] с интерцептором для логирования.
 * - [Retrofit] клиент, настроенный для работы с OkHttp и Kotlinx Serialization.
 * - [FilmsService] — интерфейс для взаимодействия с API.
 */
val networkSourceModule = module {

    /**
     * Предоставляет синглтон [Json] экземпляр конвертера.
     *
     * Используется для парсинга JSON-ответов от API.
     * @property ignoreUnknownKeys Пропускает поля в JSON-ответе, которых нет в модели данных.
     * Это предотвращает сбои, если API добавляет новые поля.
     * @property coerceInputValues Включает приведение некорректных типов.
     * Например, если API возвращает `null` для поля, которое должно быть `Int`, это предотвратит ошибку.
     */
    single {
        Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }
    }

    /**
     * Предоставляет синглтон [OkHttpClient].
     *
     * Настраивает клиент для HTTP-запросов, добавляя:
     * - Интерцептор для логирования тела запросов и ответов (в режиме отладки).
     * - Настройку таймаутов на подключение и чтение.
     * - Интерцептор для добавления заголовка "Cache-Control" для управления кэшированием.
     *
     * @return Настроенный экземпляр [OkHttpClient].
     */
    single {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else HttpLoggingInterceptor.Level.NONE
        }
        OkHttpClient.Builder()
            .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor)
            .addInterceptor { chain ->
                chain.proceed(
                    chain.request()
                        .newBuilder()
                        .header("Cache-Control", "public, max-age=$CACHE_AGE")
                        .build()
                )
            }
            .build()
    }

    /**
     * Предоставляет синглтон [Retrofit].
     *
     * Настраивает Retrofit для использования [BASE_URL], OkHttp-клиента и
     * конвертера для [Json].
     *
     * @return Настроенный экземпляр [Retrofit].
     */
    single {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(get())
            .addConverterFactory(get<Json>().asConverterFactory("application/json".toMediaType()))
            .build()
    }

    /**
     * Предоставляет синглтон [FilmsService].
     *
     * Создает и предоставляет сервис-интерфейс [FilmsService] для выполнения сетевых запросов.
     *
     * @return Реализация [FilmsService].
     */
    single {
        get<Retrofit>().create(FilmsService::class.java)
    }

    /**
     * Предоставляет синглтон [NetworkFilmsRepository].
     *
     * Создает и предоставляет репозиторий [NetworkFilmsRepository] для выполнения сетевых запросов.
     * @property FilmsService retrofit сервис для выполнения запросов.
     *
     * @return Реализация [NetworkFilmsRepositoryImpl].
     */
    single<NetworkFilmsRepository> { NetworkFilmsRepositoryImpl(get()) }
}