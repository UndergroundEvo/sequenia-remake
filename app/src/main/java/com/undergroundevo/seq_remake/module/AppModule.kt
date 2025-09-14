package com.undergroundevo.seq_remake.module

import androidx.appcompat.app.AppCompatActivity
import com.undergroundevo.core.domain.navigation.AppNavigator
import com.undergroundevo.seq_remake.navigation.AppNavigatorImpl
import org.koin.dsl.module

val appModule = module {
    factory<AppNavigator> { (activity: AppCompatActivity) ->
        AppNavigatorImpl(activity)
    }
}