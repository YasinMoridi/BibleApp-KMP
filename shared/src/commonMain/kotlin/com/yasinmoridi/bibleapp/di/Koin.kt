package com.yasinmoridi.bibleapp.di

import com.yasinmoridi.bibleapp.data.remote.BibleApi
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val appModule = module {
    single { BibleApi.createHttpClient() }
    single { BibleApi(get()) }
}

fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(appModule)
    }

// called by iOS etc
fun initKoin() = initKoin {}
