package com.project.recommender.domain.exceptions;

import java.util.UUID;

public class MovieNotFoundException extends RuntimeException {

    public MovieNotFoundException(UUID id)
    {
        super("La película con el Id " + id + " no se encuentra en la base de datos.");
    }
}
