package com.undergroundevo.feature.movie_detail.impl.presentation.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.domain.navigation.AppNavigator
import com.undergroundevo.core.domain.navigation.AppNavigator.Companion.FILM_KEY
import com.undergroundevo.core.ui.theme.SeqremakeTheme
import com.undergroundevo.feature.movie_detail.impl.R
import com.undergroundevo.feature.movie_detail.impl.presentation.componets.FilmDetailScreen
import kotlinx.serialization.json.Json
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf

/**
 * Фрагмент, который отображает подробную информацию о выбранном фильме.
 *
 * Использует Jetpack Compose для построения UI внутри фрагмента. Данные
 * о фильме передаются через аргументы фрагмента в формате JSON.
 *
 * @property navigator Навигатор, полученный с помощью Koin, для управления
 * переходами между экранами.
 * @property film Объект [Film], содержащий данные о фильме, который будет
 * отображен на экране.
 */
class FilmDetailFragment() : Fragment(R.layout.fragment_film_info) {
    /**
     * Ключ для извлечения данных о фильме из аргументов.
     */
    private val navigator: AppNavigator by inject { parametersOf(requireActivity()) }
    /**
     * Осуществляет возврат к предыдущему экрану с помощью навигатора.
     */
    private fun openFilmList() = navigator.popBackStack()
    lateinit var film: Film

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val filmJson = arguments?.getString(FILM_KEY)
        if (filmJson != null) {
            film = Json.decodeFromString<Film>(filmJson)
        }
    }
    /**
     * Создает и возвращает представление для пользовательского интерфейса фрагмента.
     *
     * Использует [ComposeView] для размещения Jetpack Compose UI. Отображает
     * [FilmDetailScreen] с данными о фильме и обработчиком нажатия на кнопку "Назад".
     *
     * @param inflater LayoutInflater для раздувания макета.
     * @param container Контейнер-родитель, к которому будет прикреплено представление.
     * @param savedInstanceState Сохраненное состояние фрагмента.
     * @return Корневое представление фрагмента.
     */
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return ComposeView(
            context = requireContext()
        ).apply {
            setContent {
                SeqremakeTheme {
                    FilmDetailScreen(
                        film = film,
                        onBackClick = { openFilmList() }
                    )
                }
            }
        }
    }
}