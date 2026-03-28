package com.jsp.movie.service;

import com.jsp.movie.dto.MovieResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;

public class MovieServiceImpl implements MovieService {

    private static final String API_KEY = "YOUR_API_KEY";

    private static final String TMDB_URL =
            "https://api.themoviedb.org/3/movie/popular?api_key=" + API_KEY;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public MovieResponseDTO getPopularMovies() {

        MovieResponseDTO response =
                restTemplate.getForObject(TMDB_URL, MovieResponseDTO.class);

        return response;
    }
}
