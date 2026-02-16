package com.project.recommender.persistence.mapper;


import com.project.recommender.domain.dto.MovieDto;
import com.project.recommender.domain.dto.UpdateMovieDto;
import com.project.recommender.persistence.entity.MovieEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

//Es para que Spring pueda inyectar esta interfaz como un bean.
//En "uses" ponemos los mappers que vamos a usar para convertir los campos que no son iguales entre MovieEntity y MovieDto, como el género y el estado.
@Mapper(componentModel = "spring", uses = {GenreMapper.class, StatusMapper.class})
public interface MovieMapper {

    /*
    * Estas anotaciones hay que ponerlas en ambos, tanto el que convierte un solo objeto como el que convierte una lista,
    * ya que si no se las ponemos al que solo devuelve un DTO dará un error.
    * *
    * **/

    //Es para que convierta se convierta de string al enum Genre, ya que en MovieEntity el género es un string y en MovieDto es un enum Genre.
    //Sucede algo similar en status, en MovieEntity es un bool y en MovieDto es un string.
    //Para esto son los qualifiedByName, que indican que método usar para convertir ciertos campos.
    @Mapping(source = "genre", target = "genre", qualifiedByName = "stringToGenre")
    @Mapping(source = "status", target = "status", qualifiedByName = "mapBooleanToString")//qualifiedByName indica el método a usar para convertir
    MovieDto toDto(MovieEntity entity);
    List<MovieDto> toDto(List<MovieEntity> entities);

    /**
     * Daba error al no poner las anotaciones sobre el método toDto que solo devuelve un DTO y no la lista, porque
     * internamente mapstruct necesita convertir un MovieEntity a MovieDto para luego convertir la lista,
     * y si no encuentra el método que convierte un solo objeto, da error.
     *
     * Por eso en lugar de repetir las anotaciones 4 veces (2 por método), lo que hacemos es poner ambas anotaciones
     * sobre los dos métodos.
     *
     * Podemos solo tener un método que sería el MovieDto toDto(MovieEntity entity) y usar streams para hacer una lista.
     * ejemplo:
     *  List<MovieDto> dtos = entities.stream()
     *     .map(movieMapper::toDto)
     *     .collect(Collectors.toList());
     *
     * Pero queda más limpio tener ambos métodos, ya que mapStruct se encarga de generar el código para convertir la lista automáticamente.
     * Al tener MovieDto toDto(MovieEntity entity) y List<MovieDto> toDto(List<MovieEntity> entities con las anotaciones.
     *
     * */

    //Source es el campos de origen, y el target el campo de destino, hacia el cual se va a mapear (convertir) el valor.
    // Y el qualifiedByName es para indicar el método a usar para convertir el valor.
    //Hereda la configuración de mapeo del método toDto, es decir, que para convertir de MovieDto a MovieEntity, se usará el mismo mapeo pero en sentido inverso.
    //Pero tenemos que repetir las anotaciones sobre los campos status y genre, porque el tipo de dato no coincide entre MovieEntity y MovieDto
    @InheritInverseConfiguration
    @Mapping(source = "genre", target = "genre", qualifiedByName = "genreToString")
    @Mapping(source = "status", target = "status", qualifiedByName = "mapStringToBoolean")
    MovieEntity toEntity(MovieDto movieDto);
    List<MovieEntity> toEntity(List<MovieDto> movieDtos);


    //Recordar que el @Mapping se usa no solo para mapear campos con diferente tipo de datos, sino también para mapear campos con diferente nombre
    //@MappingTarget se usa para indicar que el objeto que se va a actualizar es el MovieEntity, y no se va a crear uno nuevo.
    //Es decir que se va a actualizar el MovieEntity que se le pase como parámetro, con los valores del UpdateMovieDto, y no se va a crear un nuevo MovieEntity.
    //Solo se va a modificar los campos que estén presentes en el UpdateMovieDto, y los campos que no estén presentes no se modificarán en el MovieEntity.
    @Mapping(source = "genre", target = "genre", qualifiedByName = "genreToString")
    @Mapping(source = "status", target = "status", qualifiedByName = "mapStringToBoolean")
    void updateEntityFromDto(UpdateMovieDto updateMovieDto, @MappingTarget MovieEntity movieEntity);
    //El método es void porque no devuelve nada, ya que el MovieEntity se actualiza directamente en el objeto que se le pasa como parámetro, y no se crea un nuevo objeto.
    //" A través del paso por referencia, estamos actualizando la info dentro del objeto MovieEntity"

}
