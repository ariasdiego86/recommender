package com.project.recommender.domain.dto;

import com.project.recommender.domain.enums.Genre;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

// DTO (Data Transfer Object) para representar la información de una película
// Un record es una clase inmutable que se utiliza para transportar datos. Es una forma concisa de definir clases que solo contienen datos sin lógica adicional.
public record MovieDto(

        //NotBlank se asegura que no sea null ni tampoco una cadena vacía.
        @NotBlank(message = "El título no puede estar vacío.")
        String title,

        @NotNull(message = "La duración no puede ser nula.")
        Integer duration,

        @NotNull(message = "El género no puede ser nulo.")
        Genre genre,

        @PastOrPresent(message = "La fecha de lanzamiento no puede ser futura.")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        LocalDate releaseDate,

        @Min(value = 0, message = "La calificación no puede ser negativa.")
        @Max(value = 10, message = "La calificación no puede ser mayor que 10.")
        BigDecimal rating,

        @NotBlank(message = "El estado no puede estar vacío.")
        String status
) {
}
