package com.project.recommender.persistence.mapper;

import org.mapstruct.Named;

public class StatusMapper {

    @Named("mapBooleanToString")
    public static String mapBooleanToString(Boolean status)
    {
        if (status == null) return "Unknown/Null";

        return status ? "Disponible" : "No Disponible";
    }

    @Named("mapStringToBoolean")
    public static Boolean mapStringToBoolean(String status)
    {
        if (status == null) return null;

        return switch (status)
        {
            case "Disponible" -> true;
            case "No Disponible" -> false;
            default -> null;
        };
    }

}
