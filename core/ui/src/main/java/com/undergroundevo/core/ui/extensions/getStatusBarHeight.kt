package com.undergroundevo.core.ui.extensions

import android.content.Context


/**
 * Утилита для получения высоты статус бара.
 */
fun Context.getStatusBarHeight(): Int =
    resources.getDimensionPixelSize(androidx.appcompat.R.dimen.abc_action_bar_default_height_material)