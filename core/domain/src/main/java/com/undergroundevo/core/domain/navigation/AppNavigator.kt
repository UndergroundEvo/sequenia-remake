package com.undergroundevo.core.domain.navigation

import com.undergroundevo.core.domain.models.Film

/**
 * Интерфейс, определяющий контракт для навигации между экранами приложения.
 *
 */
interface AppNavigator {

    /**
     * Компаньон-объект, содержащий константы, используемые для навигации.
     */
    companion object {
        /**
         * Ключ для передачи данных о фильме между экранами.
         * Данные будут сериализованы в формат JSON.
         */
        const val FILM_KEY = "film_json"
    }

    /**
     * Переходит на экран с детальной информацией о фильме.
     *
     * @param film Объект [Film], который будет передан на целевой экран.
     */
    fun navigateToFilmDetail(film: Film)

    /**
     * Возвращается к предыдущему экрану в стеке навигации.
     */
    fun popBackStack()
}