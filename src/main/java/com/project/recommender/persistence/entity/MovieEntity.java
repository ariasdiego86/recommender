package com.project.recommender.persistence.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Setter @Getter
@Entity
@Table(name = "movies")
public class MovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 50, unique = true)
    private String title;

    @Column(nullable = false, precision = 3) //Precision, significa el número total de caracteres
    private Integer duration;

    @Column(nullable = false, length = 40)
    private String genre;// Acción, Comedia, Drama, Terror, Ciencia Ficción, Romance, Animación

    @Column(name = "relase_date") //No necesitamos poner nullable true porque es el valor por defecto
    private LocalDate releaseDate; // Formato AAAA-MM-DD

    //Antes se tenía precision = 3, scale = 2, por lo que se permitían valores de 0.00 a 9.99, 3 dígitos en total, 2 dígitos después del punto decimal
    // pero como queremos permitir hasta 10.00, entonces se cambia precision a 4, para permitir un dígito más antes del punto decimal.
    @Column(precision = 4, scale = 2) // 4 dígitos en total, 2 después del punto decimal, permite valores de 0.00 a 10.00
    private BigDecimal rating; // calificación de la película, por ejemplo: 8.5, 9.0, 10.0, etc.

    /**
     * Con precision = 4 y scale = 2:
     * 4 dígitos en total
     * 2 dígitos después del punto decimal
     * Rango: 0.00 a 99.99 (más que suficiente para calificaciones de 0 a 10)
     *
     * **/

    @Column(nullable = false, length = 1) //Length es el máximo de caracteres
    private Boolean status; // Disponible /D /true, No Disponible /N / false
    //Poner private Boolean status = false; no funciona no inicializa el valor por defecto en la base de datos, no sé por qué.
}
