package com.project.recommender.domain.repository;

import com.project.recommender.domain.dto.MovieDto;
import com.project.recommender.domain.dto.UpdateMovieDto;

import java.util.List;
import java.util.UUID;

public interface IMovieRepository {

    List<MovieDto> getAllMovies();

    MovieDto getMovieById(UUID id);

    MovieDto createMovie(MovieDto movieDto);

    MovieDto updateMovie(UpdateMovieDto movieDto, UUID id);

    void deleteMovie(UUID id);
}
