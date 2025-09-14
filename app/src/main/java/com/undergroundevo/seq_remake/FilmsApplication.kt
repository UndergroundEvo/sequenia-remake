package com.undergroundevo.seq_remake

import android.app.Application
import com.undergroundevo.common.logger.BuildConfig
import com.undergroundevo.core.data.module.dataModule
import com.undergroundevo.feature.movie_list.impl.module.featureMovieListModule
import com.undergroundevo.seq_remake.module.appModule
import com.undergroundevo.source.network.impl.module.networkSourceModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class FilmsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@FilmsApplication)
            if (BuildConfig.DEBUG) printLogger(Level.DEBUG)
            modules( appModule, dataModule, featureMovieListModule, networkSourceModule)
        }
    }
}