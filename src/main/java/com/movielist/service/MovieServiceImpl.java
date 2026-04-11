package com.movielist.service;

import com.movielist.dto.MovieRequest;
import com.movielist.dto.MovieResponse;
import com.movielist.entity.Movie;
import com.movielist.enums.Genre;
import com.movielist.enums.WatchStatus;
import com.movielist.exception.ResourceNotFoundException;
import com.movielist.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    private MovieResponse toResponse(Movie movie) {
        return MovieResponse.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .director(movie.getDirector())
                .releaseYear(movie.getReleaseYear())
                .rating(movie.getRating())
                .description(movie.getDescription())
                .genre(movie.getGenre())
                .status(movie.getStatus())
                .build();
    }

    private Movie toEntity(MovieRequest request) {
        return Movie.builder()
                .title(request.getTitle())
                .director(request.getDirector())
                .releaseYear(request.getReleaseYear())
                .rating(request.getRating())
                .description(request.getDescription())
                .genre(request.getGenre())
                .status(request.getStatus())
                .build();
    }

    @Override
    public MovieResponse addMovie(MovieRequest request) {
        return toResponse(movieRepository.save(toEntity(request)));
    }

    @Override
    public List<MovieResponse> getAllMovies() {
        return movieRepository.findAll()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public MovieResponse getMovieById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
        return toResponse(movie);
    }

    @Override
    public MovieResponse updateMovie(Long id, MovieRequest request) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
        movie.setTitle(request.getTitle());
        movie.setDirector(request.getDirector());
        movie.setReleaseYear(request.getReleaseYear());
        movie.setRating(request.getRating());
        movie.setDescription(request.getDescription());
        movie.setGenre(request.getGenre());
        movie.setStatus(request.getStatus());
        return toResponse(movieRepository.save(movie));
    }

    @Override
    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
        movieRepository.delete(movie);
    }

    @Override
    public List<MovieResponse> filterByGenre(Genre genre) {
        return movieRepository.findByGenre(genre)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MovieResponse> filterByStatus(WatchStatus status) {
        return movieRepository.findByStatus(status)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MovieResponse> filterByGenreAndStatus(Genre genre, WatchStatus status) {
        return movieRepository.findByGenreAndStatus(genre, status)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MovieResponse> searchByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }
}