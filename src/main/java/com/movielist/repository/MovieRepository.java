package com.movielist.repository;

import com.movielist.entity.Movie;
import com.movielist.enums.Genre;
import com.movielist.enums.WatchStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByGenre(Genre genre);
    List<Movie> findByStatus(WatchStatus status);
    List<Movie> findByGenreAndStatus(Genre genre, WatchStatus status);
    List<Movie> findByTitleContainingIgnoreCase(String title);
}