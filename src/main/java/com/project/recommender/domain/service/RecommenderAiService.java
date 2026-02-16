package com.project.recommender.domain.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface RecommenderAiService {

    //{{platform}} tiene que ir entre 2 llaves y ser igual al nombre del parámetro (la annotation de abajo)
    @UserMessage("""
                Genera un saludo de bienvenida a la plataforma de recomendaciones {{platform}} de rutinas de gym, películas, y videojuegos, usa menos de 120 caracteres
                y hazlo con lenguaje natural, agrega emojis para decorar el mensaje (máximo 3 emojis) Usa negrita para palabras claves.
            """)
    String generateGreeting(@V("platform") String platform);


    @SystemMessage("""
            Eres un experto en cine que recomienda películas personalizadas según los gustos del usuario.
            Debes recomendar máximo 3 películas.
            No incluyas películas que estén por fuera de esta plataforma (recommender)
            """)
    String generateMovieRecommendation(@UserMessage  String userPreferences);
}
