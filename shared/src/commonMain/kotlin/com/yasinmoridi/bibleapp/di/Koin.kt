package com.yasinmoridi.bibleapp.di

import com.yasinmoridi.bibleapp.data.remote.BibleApi
import com.yasinmoridi.bibleapp.presentation.feature.home.HomeVM
import com.yasinmoridi.bibleapp.presentation.feature.splash.SplashVM
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val appModule = module {
    single { BibleApi.createHttpClient() }
    single { BibleApi(get()) }

    viewModelOf(::SplashVM)
    viewModelOf(::HomeVM)
}

fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(appModule)
    }

// called by iOS etc
fun initKoin() = initKoin {}
