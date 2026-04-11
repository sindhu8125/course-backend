package com.movielist.service;


import com.movielist.dto.MovieRequest;
import com.movielist.dto.MovieResponse;
import com.movielist.enums.Genre;
import com.movielist.enums.WatchStatus;

import java.util.List;

public interface MovieService {
    MovieResponse addMovie(MovieRequest request);
    List<MovieResponse> getAllMovies();
    MovieResponse getMovieById(Long id);
    MovieResponse updateMovie(Long id, MovieRequest request);
    void deleteMovie(Long id);
    List<MovieResponse> filterByGenre(Genre genre);
    List<MovieResponse> filterByStatus(WatchStatus status);
    List<MovieResponse> filterByGenreAndStatus(Genre genre, WatchStatus status);
    List<MovieResponse> searchByTitle(String title);
}
