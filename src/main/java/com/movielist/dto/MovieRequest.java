package com.movielist.dto;

import com.movielist.enums.Genre;
import com.movielist.enums.WatchStatus;
import lombok.Data;

@Data
public class MovieRequest {
    private String title;
    private String director;
    private int releaseYear;
    private double rating;
    private String description;
    private Genre genre;
    private WatchStatus status;
}