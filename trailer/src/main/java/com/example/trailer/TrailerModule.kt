package com.example.trailer

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val trailerModule = module {
    viewModelOf(::TrailerViewModel)
}