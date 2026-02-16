package com.project.recommender.persistence;

import com.project.recommender.domain.dto.MovieDto;
import com.project.recommender.domain.dto.UpdateMovieDto;
import com.project.recommender.domain.exceptions.MovieAlreadyExistsException;
import com.project.recommender.domain.exceptions.MovieNotFoundException;
import com.project.recommender.domain.repository.IMovieRepository;
import com.project.recommender.persistence.entity.MovieEntity;
import com.project.recommender.persistence.mapper.MovieMapper;
import com.project.recommender.persistence.repositories.MovieJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

//Debemos colocar esta anotación para que Spring la detecte como un componente de persistencia y pueda inyectarla en MovieService
//Sin esta anotación, Spring no la detectará y no podrá inyectarla en MovieService, lo que resultará en un error de dependencia no satisfecha en el MovieService.
@Repository
public class MovieEntityRepository implements IMovieRepository {

    private final MovieJpaRepository movieJpaRepository;

    private final MovieMapper movieMapper;

    public MovieEntityRepository(MovieJpaRepository movieJpaRepository, MovieMapper movieMapper) {
        this.movieJpaRepository = movieJpaRepository;
        this.movieMapper = movieMapper;
    }

    @Override
    public List<MovieDto> getAllMovies() {
        return this.movieMapper.toDto(this.movieJpaRepository.findAll());
    }

    @Override
    public MovieDto getMovieById(UUID id) {
        MovieEntity movieEntity = this.movieJpaRepository.findById(id).orElse(null);
        return this.movieMapper.toDto(movieEntity);
    }

    @Override
    public MovieDto createMovie(MovieDto movieDto) {

        if (this.movieJpaRepository.findFirstByTitle(movieDto.title()) != null)
            throw new MovieAlreadyExistsException(movieDto.title());

        return this.movieMapper.toDto(this.movieJpaRepository.save(this.movieMapper.toEntity(movieDto)));
    }

    @Override
    public MovieDto updateMovie(UpdateMovieDto updateMovieDto, UUID id) {
        MovieEntity movieEntity = this.movieJpaRepository.findById(id).orElse(null);

        if(movieEntity == null) throw new MovieNotFoundException(id);

        //Acá "setearíamos" cada valor uno por uno, modificando el entity para actualizarlo. Pero usamos MapStruct
        this.movieMapper.updateEntityFromDto(updateMovieDto, movieEntity);

        return this.movieMapper.toDto(this.movieJpaRepository.save(movieEntity));
    }

    @Override
    public void deleteMovie(UUID id) {

        if(this.movieJpaRepository.existsById(id))
            this.movieJpaRepository.deleteById(id);
        else
            throw new MovieNotFoundException(id);
    }


}
