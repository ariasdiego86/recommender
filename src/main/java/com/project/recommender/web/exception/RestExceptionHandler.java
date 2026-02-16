package com.project.recommender.web.exception;


import com.project.recommender.domain.exceptions.MovieAlreadyExistsException;
import com.project.recommender.domain.exceptions.MovieNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

// Esta clase se encargará de manejar las excepciones que ocurran en los controladores REST y devolver respuestas adecuadas al cliente.
// La anotación @RestControllerAdvice indica que esta clase es un controlador de excepciones global para los controladores REST.
// Esto significa que cualquier excepción que ocurra en los controladores REST será manejada por esta clase,
// y se pueden definir métodos específicos para manejar diferentes tipos de excepciones y devolver respuestas personalizadas al cliente.
@RestControllerAdvice
public class RestExceptionHandler {

    //Indicamos que este método va a manejar las excepciones de tipo MovieAlreadyExistsException,
    // y que va a devolver una respuesta con un cuerpo de tipo Error (que es una clase (record) que crearemos para representar los errores)
    //Podríamos poner código de estado HTTP adecuado (por ejemplo, 409 Conflict). (status(HttpStatus.CONFLICT))
    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<Error> handleException(MovieAlreadyExistsException ex)
    {
        Error error = new Error("Movie already exists", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<Error> handleException(MovieNotFoundException ex)
    {
        Error error = new Error("Película no encontrada", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        //Si no le ponemos el .body(error) devolverá una respuesta sin cuerpo, y no se verá el mensaje de error personalizado que se creó.
    }

    //Captura las excepciones de validación que ocurren cuando los datos enviados por el cliente
    //no cumplen con las restricciones definidas en los DTOs (por ejemplo, @NotNull, @Size, etc.).
    //De la dependencia starter-validation
    @ExceptionHandler(MethodArgumentNotValidException.class)//Obviamente, no se necesita crear la clase
    public ResponseEntity<List<Error>> handleException(MethodArgumentNotValidException ex)
    {
        List<Error> errors = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->{
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.add(new Error(fieldName, errorMessage));
        });

        return ResponseEntity.badRequest().body(errors);
    }

    //Para controlar las excepciones no controladas o genéricas, es decir,
    // aquellas que no pueden ser procesadas por los métodos anteriores,
    // y que podrían ser causadas por errores inesperados en el servidor, base de datos o en la lógica de la aplicación.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception ex)
    {
        Error error = new Error("Error interno del servidor", ex.getMessage());
        ex.printStackTrace(); // Imprime la traza de la excepción en la consola para facilitar la depuración.
        return ResponseEntity.internalServerError().body(error);
    }
}
