package com.albert.apps.BuscarSatelite.model.DTO;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EtapaDTO(
    @JsonAlias("alt")
    String altura,
    @JsonAlias("az")
    String direccion,
    @JsonAlias("az_octant")
    String direccionCardinal,
    @JsonAlias("utc_datetime")
    String tiempo,
    @JsonAlias("utc_timestamp")
    int tiempoInstantaneo,
    @JsonAlias("is_sunlit")
    Boolean iluminado,
    @JsonAlias("visible")
    Boolean visible
    ){
}
