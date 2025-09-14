package com.undergroundevo.seq_remake.navigation

import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import com.undergroundevo.core.domain.models.Film
import com.undergroundevo.core.domain.navigation.AppNavigator
import com.undergroundevo.core.domain.navigation.AppNavigator.Companion.FILM_KEY
import com.undergroundevo.seq_remake.R
import kotlinx.serialization.json.Json

class AppNavigatorImpl(
    private val activity: AppCompatActivity
) : AppNavigator {
    override fun navigateToFilmDetail(film: Film) {
        val filmJson = Json.encodeToString(Film.serializer(), film)
        val bundle = bundleOf(FILM_KEY to filmJson)

        val navController = activity
            .supportFragmentManager
            .findFragmentById(R.id.view_container)
            ?.findNavController()

        navController?.navigate(R.id.navigate_toFilmDetail, bundle)
    }

    override fun popBackStack() {
        val navController = activity
            .supportFragmentManager
            .findFragmentById(R.id.view_container)
            ?.findNavController()
        navController?.popBackStack()
    }
}