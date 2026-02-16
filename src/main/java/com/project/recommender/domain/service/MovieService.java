package com.project.recommender.domain.service;

import com.project.recommender.domain.dto.MovieDto;
import com.project.recommender.domain.dto.UpdateMovieDto;
import com.project.recommender.domain.repository.IMovieRepository;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MovieService {

    private final IMovieRepository movieRepository;

    @Autowired //No es necesario si solo hay un constructor
    public MovieService(IMovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }


    //Anotación de langchain4j para indicar que este método es una herramienta que puede ser usada por un agente.
    @Tool("Busca todas las películas disponibles en esta plataforma (recommender)")
    public List<MovieDto> getAllMovies() {
        return this.movieRepository.getAllMovies();
    }

    public MovieDto getMovieById(UUID id)
    {
        return this.movieRepository.getMovieById(id);
    }

    public MovieDto createMovie(MovieDto movieDto)
    {
        return this.movieRepository.createMovie(movieDto);
    }

    public MovieDto updateMovie(UpdateMovieDto updateMovieDto, UUID id)
    {
        return this.movieRepository.updateMovie(updateMovieDto, id);
    }

    public void deleteMovie(UUID id)
    {
        this.movieRepository.deleteMovie(id);
    }
}
