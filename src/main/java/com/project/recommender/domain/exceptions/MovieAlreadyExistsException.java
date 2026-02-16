package com.project.recommender.domain.exceptions;

public class MovieAlreadyExistsException extends RuntimeException{

    public MovieAlreadyExistsException(String movie) {
        super("La película " + movie + " ya existe en la base de datos.");
    }
}
