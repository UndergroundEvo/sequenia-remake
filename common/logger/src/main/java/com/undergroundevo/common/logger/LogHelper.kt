package com.undergroundevo.common.logger

import android.util.Log
import com.undergroundevo.common.logger.LogHelper.DEFAULT_TAG

/**
 * [LogHelper] — вспомогательный объект для удобного логирования в приложении.
 *
 * Особенности:
 * - Работает только в режиме отладки (проверяется [BuildConfig.DEBUG]).
 * - Оборачивает стандартные методы [Log] (`d`, `e`, `i`, `w`, `v`).
 * - Позволяет задавать собственный тег или использовать тег по умолчанию.
 *
 *
 * ### Пример использования:
 * ```kotlin
 * // Логирование отладочного сообщения
 * LogHelper.d("Это debug-сообщение")
 *
 * // Логирование ошибки с тегом
 * LogHelper.e("Что-то пошло не так", tag = "MainActivity")
 *
 * // Логирование исключения
 * try {
 *     val result = 10 / 0
 * } catch (e: Exception) {
 *     LogHelper.e("Ошибка вычислений", throwable = e)
 * }
 *
 * // Логирование информационного сообщения
 * LogHelper.i("Приложение запущено", tag = "AppInit")
 * ```
 */
object LogHelper {

    private const val DEFAULT_TAG = "Anonymous object"

    /**
     * Записывает [Log.d] (debug).
     *
     * @param message Сообщение для логирования.
     * @param tag Тег для логирования. Если не указан, используется [DEFAULT_TAG].
     */
    fun d(message: String, tag: String = DEFAULT_TAG) {
        if (BuildConfig.DEBUG) {
            Log.d(tag, message)
        }
    }

    /**
     * Записывает [Log.e] (error).
     *
     * @param message Сообщение для логирования.
     * @param tag Тег для логирования. Если не указан, используется [DEFAULT_TAG].
     * @param throwable Исключение, которое нужно записать (опционально).
     */
    fun e(message: String, tag: String = DEFAULT_TAG, throwable: Throwable? = null) {
        if (BuildConfig.DEBUG) {
            if (throwable != null) {
                Log.e(tag, message, throwable)
            } else {
                Log.e(tag, message)
            }
        }
    }

    /**
     * Записывает [Log.i] (info).
     *
     * @param message Сообщение для логирования.
     * @param tag Тег для логирования. Если не указан, используется [DEFAULT_TAG].
     */
    fun i(message: String, tag: String = DEFAULT_TAG) {
        if (BuildConfig.DEBUG) {
            Log.i(tag, message)
        }
    }

    /**
     * Записывает [Log.w] (warning).
     *
     * @param message Сообщение для логирования.
     * @param tag Тег для логирования. Если не указан, используется [DEFAULT_TAG].
     */
    fun w(message: String, tag: String = DEFAULT_TAG) {
        if (BuildConfig.DEBUG) {
            Log.w(tag, message)
        }
    }

    /**
     * Записывает [Log.v] (verbose).
     *
     * @param message Сообщение для логирования.
     * @param tag Тег для логирования. Если не указан, используется [DEFAULT_TAG].
     */
    fun v(message: String, tag: String = DEFAULT_TAG) {
        if (BuildConfig.DEBUG) {
            Log.v(tag, message)
        }
    }
}