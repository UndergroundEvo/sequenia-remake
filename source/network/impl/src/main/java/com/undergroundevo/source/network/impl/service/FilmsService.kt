package com.undergroundevo.source.network.impl.service

import com.undergroundevo.source.network.api.models.FilmsResponseDto
import retrofit2.http.GET

/**
 * FilmsService - интерфейс представляющий собой сервис для рабы с API фильмов.
 *
 * */
interface FilmsService {
    /**
     * Получает список фильмов с сервера.
     *
     * @return [FilmsResponseDto] Обертка ответа с сервера
     */
    @GET("/sequeniatesttask/films.json")
    suspend fun getFilms() : FilmsResponseDto
}