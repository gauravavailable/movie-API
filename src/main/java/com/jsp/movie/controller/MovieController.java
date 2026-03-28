package com.jsp.movie.controller;

import com.jsp.movie.dto.MovieResponseDTO;
import com.jsp.movie.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("/popular")
    public MovieResponseDTO getPopularMovies() {
        return movieService.getPopularMovies();
    }
}
