package com.project.recommender.persistence.repositories;

import com.project.recommender.persistence.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

public interface MovieJpaRepository extends JpaRepository<MovieEntity, UUID> {

    /**
     * No necesitamos hacer un consulta SQL porque Spring Data JPA se encarga de generar la consulta automáticamente a partir del nombre del método.
     * Ya que el método se llama "findFirstByTitle", Spring Data JPA entiende que queremos buscar la primera película que tenga el título especificado.
     * Estos métodos se llaman "query methods"
     * y son una característica de Spring Data JPA que nos permite definir consultas de manera declarativa a través del nombre del método,
     * sin necesidad de escribir consultas SQL explícitas.
     *
     * **/
    MovieEntity findFirstByTitle(String title);

}
