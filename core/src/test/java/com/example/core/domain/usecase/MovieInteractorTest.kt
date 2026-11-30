package com.example.core.domain.usecase

import com.example.core.domain.model.MovieDomain
import com.example.core.domain.model.MovieTrailerDomain
import com.example.core.domain.repository.MovieRepository
import com.example.core.domain.utils.Resource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`

@Suppress("UnusedFlow")
class MovieInteractorTest {

    private lateinit var repository: MovieRepository
    private lateinit var interactor: MovieInteractor

    @Before
    fun setUp() {
        repository = mock(MovieRepository::class.java)
        interactor = MovieInteractor(repository)
    }

    private fun createDummyMovie(isFavorite: Boolean = false) = MovieDomain(
        adult = "false",
        backdropPath = "/back.jpg",
        genreIds = listOf(1, 2),
        id = 1,
        originalLanguage = "en",
        originalTitle = "Inception",
        overview = "A mind-bending thriller",
        popularity = 9.5,
        posterPath = "/poster.jpg",
        releaseDate = "2010-07-16",
        title = "Inception",
        video = false,
        voteAverage = 8.8,
        voteCount = 1000,
        isFavorite = isFavorite
    )

    @Test
    fun `getAllMovie should return flow of Resource from repository`() = runTest {
        val dummyMovies = listOf(createDummyMovie())
        val expectedResource = Resource.Success(dummyMovies)
        `when`(repository.getAllMovie()).thenReturn(flowOf(expectedResource))

        val result = interactor.getAllMovie().first()

        assertEquals(expectedResource, result)
        verify(repository).getAllMovie()
    }

    @Test
    fun `getFavoriteMovie should return flow of favorite movies from repository`() = runTest {
        val dummyFavorites = listOf(createDummyMovie(isFavorite = true))
        `when`(repository.getFavoriteMovie()).thenReturn(flowOf(dummyFavorites))

        val result = interactor.getFavoriteMovie().first()

        assertEquals(dummyFavorites, result)
        verify(repository).getFavoriteMovie()
    }

    @Test
    fun `setFavoriteMovie should delegate to repository`() {
        val dummyMovie = createDummyMovie()

        interactor.setFavoriteMovie(dummyMovie, true)

        verify(repository).setFavoriteMovie(dummyMovie, true)
    }

    @Test
    fun `getTrailerMovie should return flow of trailers from repository`() = runTest {
        val dummyTrailers = listOf(
            MovieTrailerDomain(
                title = "Trailer 1",
                videoPath = "https://youtube.com/watch?v=123",
                thumbnailPath = "/thumb.jpg"
            )
        )
        val expectedResource = Resource.Success(dummyTrailers)
        `when`(repository.getTrailerMovies()).thenReturn(flowOf(expectedResource))

        val result = interactor.getTrailerMovie().first()

        assertEquals(expectedResource, result)
        verify(repository).getTrailerMovies()
    }
}
