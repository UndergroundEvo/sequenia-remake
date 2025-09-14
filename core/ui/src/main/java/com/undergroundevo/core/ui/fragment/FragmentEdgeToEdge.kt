package com.undergroundevo.core.ui.fragment

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.core.content.ContextCompat
import androidx.core.graphics.ColorUtils
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.undergroundevo.core.ui.extensions.getStatusBarHeight


/**
 * Фрагмент для организации edge-to-edge интерфейса с поддержкой тулбара и системных отступов.
 *
 * Данный фрагмент инкапсулирует:
 * - установку цветов статус бара и его прозрачности,
 * - настройку insets для root-контейнера,
 * - управление тулбаром (показ/скрытие при скролле),
 * - возможность переиспользования как в XML-разметке, так и в Compose.
 *
 * Использование:
 * 1. Наследуйтесь от [FragmentEdgeToEdge] вместо обычного [Fragment].
 * 2. Передайте layoutId через конструктор (например `R.layout.fragment_film_list`).
 * 3. В `onViewCreated` вызывайте `setupEdgeToEdge(toolbarView, scrollableView)`.
 *
 * При желании можно переопределить:
 * - [toolbarColorRes] — цвет тулбара,
 * - [onInsetsApplied] — обработка отступов для дочерних вью.
 */
abstract class FragmentEdgeToEdge(
    @LayoutRes layoutId: Int,
) : Fragment(layoutId) {

    protected open val toolbarTitle: String? = null
    protected open val toolbarColorRes: Int = com.undergroundevo.core.ui.R.color.app_toolbar_bar_color

    var isToolbarVisible = true
    var toolbarHeight: Int = 0
    var statusBarHeight: Int = 0
    private var toolbarColor: Int = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        statusBarHeight = requireContext().getStatusBarHeight()
        toolbarHeight = requireContext().getStatusBarHeight() // скрывает чтобы полностью скрылся
        toolbarColor = ContextCompat.getColor(requireContext(), toolbarColorRes)
        updateStatusBarColor(toolbarColor)
    }

    /**
     * Настройка edge-to-edge: тулбар + системные окна + поведение при скролле.
     *
     * @param toolbar ссылка на тулбар.
     * @param scrollableView скроллируемый список (RecyclerView, NestedScrollView и т.д.).
     * @param statusBarBackground вью для закрашивания status bar (обычно View сверху).
     */
    protected fun setupEdgeToEdge(
        toolbar: View,
        scrollableView: RecyclerView,
        statusBarBackground: View
    ) {

        ViewCompat.setOnApplyWindowInsetsListener(requireView()) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            statusBarBackground.layoutParams.height = systemBars.top
            statusBarBackground.requestLayout()

            (toolbar.layoutParams as? ViewGroup.MarginLayoutParams)?.topMargin = systemBars.top

            scrollableView.setPadding(
                0,
                systemBars.top + toolbarHeight,
                0,
                systemBars.bottom
            )

            onInsetsApplied(insets)
            WindowInsetsCompat.CONSUMED
        }

        scrollableView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            private val toolbarTotalHeight = statusBarHeight + toolbarHeight

            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                val scrollY = recyclerView.computeVerticalScrollOffset()
                when {
                    dy > 0 && scrollY > toolbarTotalHeight && isToolbarVisible -> hideToolbar(toolbar, statusBarBackground)
                    dy < 0 && !isToolbarVisible -> showToolbar(toolbar, statusBarBackground)
                    scrollY <= 0 && !isToolbarVisible -> showToolbar(toolbar, statusBarBackground)
                }
            }
        })
    }

    /**
     * Можно переопределить для кастомной логики применения insets к дочерним вью.
     */
    protected open fun onInsetsApplied(insets: WindowInsetsCompat) = Unit

    fun hideToolbar(toolbar: View, statusBarBackground: View) {
        isToolbarVisible = false
        toolbar.animate()
            .translationY(-(statusBarHeight * 2 + toolbarHeight).toFloat())
            .setDuration(300)
            .start()
        statusBarBackground.animate()
            .alpha(0f)
            .setDuration(300)
            .start()
        updateStatusBarColor(Color.TRANSPARENT)
    }

    private fun showToolbar(toolbar: View, statusBarBackground: View) {
        isToolbarVisible = true
        toolbar.animate()
            .translationY(0f)
            .setDuration(300)
            .start()
        statusBarBackground.animate()
            .alpha(1f)
            .setDuration(300)
            .start()
        updateStatusBarColor(toolbarColor)
    }

    private fun updateStatusBarColor(color: Int) {
        val window = requireActivity().window
        val insetsController = WindowCompat.getInsetsController(window, window.decorView)
        val isLightColor = ColorUtils.calculateLuminance(color) > 0.5
        insetsController.isAppearanceLightStatusBars = isLightColor
    }
}