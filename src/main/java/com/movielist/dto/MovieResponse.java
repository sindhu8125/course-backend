package com.movielist.dto;

import com.movielist.enums.Genre;
import com.movielist.enums.WatchStatus;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieResponse {
    private Long id;
    private String title;
    private String director;
    private int releaseYear;
    private double rating;
    private String description;
    private Genre genre;
    private WatchStatus status;
}