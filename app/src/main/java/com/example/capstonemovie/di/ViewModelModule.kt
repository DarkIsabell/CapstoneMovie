package com.example.capstonemovie.di

import com.example.capstonemovie.detail.DetailMovieViewModel
import com.example.capstonemovie.movie.viewmodel.MovieViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::MovieViewModel)
    viewModelOf(::DetailMovieViewModel)
}