package com.undergroundevo.common.vibration

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.vibrationDataStore by preferencesDataStore(name = "vibration_settings")

/**
 * [VibrationHelper] — утилитный класс для работы с вибрацией и тактильной отдачей (haptic feedback).
 *
 * Возможности:
 * - Включение/выключение вибрации через [DataStore].
 * - Простая вибрация заданной длительности.
 * - Использование предопределённых haptic-эффектов (например, клик, двойной клик).
 *
 * Работает с API >= 16, корректно обрабатывая разные версии Android:
 * - API >= 31 (S): используется [VibratorManager].
 * - API >= 26 (O): [VibrationEffect].
 * - API < 26: устаревший метод [Vibrator.vibrate].
 *
 * ### Пример использования
 * ```kotlin
 * val vibrationHelper = VibrationHelper(context)
 *
 * // Включение вибрации
 * lifecycleScope.launch {
 *     vibrationHelper.setVibrationEnabled(true)
 * }
 *
 * // Проверка текущего состояния
 * lifecycleScope.launch {
 *     vibrationHelper.isVibrationEnabled.collect { enabled ->
 *         LogHelper("Vibration", "Вибрация включена: $enabled")
 *     }
 * }
 *
 * // Простая вибрация
 * lifecycleScope.launch {
 *     vibrationHelper.vibrate(100) // 100 мс
 * }
 *
 * // Haptic-эффект (например, "тяжёлый клик")
 * lifecycleScope.launch {
 *     vibrationHelper.vibrateHaptic(VibrationEffect.EFFECT_HEAVY_CLICK)
 * }
 * ```
 *
 * @param context [Context] приложения или активити
 */
class VibrationHelper(private val context: Context) {

    /** Экземпляр [Vibrator], совместимый с разными версиями Android */
    private val vibrator: Vibrator by lazy {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vm.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }
    }

    companion object {
        /** Ключ для хранения состояния вибрации в [DataStore] */
        private val VIBRATION_ENABLED_KEY = booleanPreferencesKey("vibration_enabled")
    }

    /**
     * Поток, содержащий текущее состояние вибрации (включена/выключена).
     *
     * По умолчанию значение `true`, если настройка ещё не установлена.
     */
    val isVibrationEnabled: Flow<Boolean> =
        context.vibrationDataStore.data.map { prefs ->
            prefs[VIBRATION_ENABLED_KEY] ?: true
        }

    /**
     * Устанавливает состояние вибрации (включено/выключено).
     *
     * @param enabled `true` — включить вибрацию, `false` — выключить
     */
    suspend fun setVibrationEnabled(enabled: Boolean) {
        context.vibrationDataStore.edit { prefs ->
            prefs[VIBRATION_ENABLED_KEY] = enabled
        }
    }

    /**
     * Запускает простую одноразовую вибрацию заданной длительности.
     *
     * Если вибрация отключена в настройках ([isVibrationEnabled]), метод ничего не сделает.
     *
     * @param duration длительность вибрации в миллисекундах (по умолчанию `50`)
     */
    suspend fun vibrate(duration: Long = 50L) {
        if (!isEnabled()) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(duration, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(duration)
        }
    }

    /**
     * Запускает предопределённый haptic-эффект (например, клик, двойной клик).
     *
     * Если API < 29 (Q), вместо haptic-эффекта используется fallback — короткая вибрация.
     *
     * @param effect предопределённый эффект ([VibrationEffect.EFFECT_CLICK], [VibrationEffect.EFFECT_HEAVY_CLICK] и т. д.)
     */
    suspend fun vibrateHaptic(effect: Int = VibrationEffect.EFFECT_CLICK) {
        if (!isEnabled()) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            vibrator.vibrate(
                VibrationEffect.createPredefined(effect)
            )
        } else {
            vibrate(40L) // fallback
        }
    }

    /**
     * Проверяет текущее состояние вибрации из [DataStore].
     *
     * @return `true`, если вибрация включена, иначе `false`.
     */
    private suspend fun isEnabled(): Boolean {
        return isVibrationEnabled.first()
    }
}