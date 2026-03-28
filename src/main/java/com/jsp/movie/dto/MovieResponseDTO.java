package com.jsp.movie.dto;

import lombok.Data;

import java.util.List;

@Data
public class MovieResponseDTO {
    private int page;
    private List<Movie> results;

    @Data
    public static class Movie {
        private int id;
        private String title;
        private String overview;
        private String release_date;
        private double vote_average;
    }
}
