package com.project.recommender.persistence.mapper;

import com.project.recommender.domain.enums.Genre;
import org.mapstruct.Named;

public class GenreMapper {

    @Named("stringToGenre")//Es para que funcione automáticamente en MapStruct cuando se necesite convertir un String a Genre, y viceversa.
    public static Genre stringToGenre(String genre) {
        if (genre == null)
            return null;

        return switch (genre.toUpperCase())
        {
            case "ACCIÓN" -> Genre.ACTION;
            case "COMEDIA" -> Genre.COMEDY;
            case "DRAMA" -> Genre.DRAMA;
            case "TERROR" -> Genre.HORROR;
            case "ROMANCE" -> Genre.ROMANCE;
            case "THRILLER" -> Genre.THRILLER;
            case "FANTASÍA" -> Genre.FANTASY;
            case "ANIMACIÓN" -> Genre.ANIMATION;
            case "AVENTURA" -> Genre.ADVENTURE;
            case "CIENCIA FICCIÓN", "SCIENCE-FICTION", "SCIENCE FICTION" -> Genre.SCIENCE_FICTION;
            case "DOCUMENTAL" -> Genre.DOCUMENTARY;
            case "MISTERIO" -> Genre.MYSTERY;
            case "BIOGRAFÍA" -> Genre.BIOGRAPHY;
            case "CRIMEN" -> Genre.CRIME;
            case "FAMILIAR" -> Genre.FAMILY;
            case "CLÁSICO", "CLASICO" -> Genre.CLASSIC;
            default -> null; // O puedes lanzar una excepción si el género no es reconocido
        };
    }

    @Named("genreToString")
    public static String genreToString(Genre genre) {
        if (genre == null)
            return null;

        return switch (genre)
        {
            case ACTION -> "Acción";
            case COMEDY -> "Comedia";
            case DRAMA -> "Drama";
            case HORROR -> "Terror";
            case ROMANCE -> "Romance";
            case THRILLER -> "Thriller";
            case FANTASY -> "Fantasía";
            case ANIMATION -> "Animación";
            case ADVENTURE -> "Aventura";
            case SCIENCE_FICTION -> "Ciencia Ficción";
            case DOCUMENTARY -> "Documental";
            case MYSTERY -> "Misterio";
            case BIOGRAPHY -> "Biografía";
            case CRIME -> "Crimen";
            case FAMILY -> "Familiar";
            case CLASSIC -> "Clásico";
        };
    }
}
