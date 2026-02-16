package com.project.recommender.web.controller;


import com.project.recommender.domain.dto.MovieDto;
import com.project.recommender.domain.dto.SuggestRequestDto;
import com.project.recommender.domain.dto.UpdateMovieDto;
import com.project.recommender.domain.service.MovieService;
import com.project.recommender.domain.service.RecommenderAiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController()
@RequestMapping("/movies")
@Tag(name = "MovieController", description = "Controlador para gestionar las películas en la plataforma de recommender.")//Anotación de Swagger para documentar el controlador.
public class MovieController {

    private final MovieService movieService;
    private final RecommenderAiService aiService;

    @Autowired //No es necesario si solo hay un constructor
    public MovieController(MovieService movieService, RecommenderAiService aiService) {
        this.movieService = movieService;
        this.aiService = aiService;
    }


    @GetMapping
    public ResponseEntity<List<MovieDto>> getAllMovies()
    {
        return ResponseEntity.ok(this.movieService.getAllMovies());
    }

    //PathVariable es para indicar que el valor del Id se va a tomar de la URL, en este caso de /movies/{id} y claro puedo cambiar por eso el variable
    @GetMapping("/{id}")
    @Operation(
            summary = "Obtiene una película por su Id",
            description = "Este endpoint permite obtener los detalles de una película específica utilizando su Id único.",
            responses = { //Los response se ponen en base a lo que el método devuelve, en este caso devuelve exitosamente un MovieDto con el código 200 (OK),
                    // pero si no encuentra la película devuelve un 404 sin cuerpo, entonces ponemos un response para cada caso.
                    @ApiResponse(responseCode = "200", description = "Película encontrada y devuelta correctamente."),
                    @ApiResponse(responseCode = "404", description = "No se encontró una película con el Id proporcionado."
                            ,content = @Content)//content = @Content indica que no hay cuerpo en la respuesta
                                                //Para que no muestre cuerpo en la documentación de Swagger.
            }
    )
    public ResponseEntity<MovieDto> getMovieById(@Parameter(description = "ID de la película", example = "e7b8c9d0-a1b2-4c3d-8e9f-0a1b2c3d4e5f") @PathVariable UUID id)
    {
        MovieDto movieDto = this.movieService.getMovieById(id);

        if(movieDto == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(movieDto);
    }

    @PostMapping
    public ResponseEntity<MovieDto> createMovie(@RequestBody @Valid MovieDto movieDto)
    {
        MovieDto createdMovie = this.movieService.createMovie(movieDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdMovie);
    }

    //Tenemos que poner así él id "/{id}" para que Spring sepa que él id se va a tomar de la URL, y no del body.
    // Y también claro, la anotación @PathVariable para él Id.
    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> updateMovie(@RequestBody @Valid UpdateMovieDto movieDto, @PathVariable UUID id)
    {
        MovieDto updatedMovie = this.movieService.updateMovie(movieDto, id);

        if(updatedMovie == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updatedMovie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable UUID id)
    {
        this.movieService.deleteMovie(id);
        return ResponseEntity.ok().build();
    }

    //Recommender de películas personalizado según los gustos del usuario
    @PostMapping("/suggest")
    public ResponseEntity<String> getMovieRecommendation(@RequestBody SuggestRequestDto suggestRequestDto)
    {
        return ResponseEntity.ok(this.aiService.generateMovieRecommendation(suggestRequestDto.userPreferences()));
    }

}
