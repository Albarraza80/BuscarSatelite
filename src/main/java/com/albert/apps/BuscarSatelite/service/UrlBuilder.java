package com.albert.apps.BuscarSatelite.service;

public class UrlBuilder{
    private String latitud;
    private String longitud;
    private String url;

    public UrlBuilder( String latitud, String longitud ){
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String urlGenerate(){

        url = "https://sat.terrestre.ar/passes/25544?" +
              "lat=" + this.latitud + "&" + "lon=" + this.longitud + "&limit=1&days=7";
        return url;
    }
}
