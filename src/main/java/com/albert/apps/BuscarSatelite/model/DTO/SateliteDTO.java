package com.albert.apps.BuscarSatelite.model.DTO;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SateliteDTO(
    @JsonAlias("rise")
    EtapaDTO salida,
    @JsonAlias("culmination")
    EtapaDTO masAlto,
    @JsonAlias("set")
    EtapaDTO oculto,
    @JsonAlias("visible")
    Boolean visible,
    @JsonAlias("norad_id")
    int id_norad
){
}
