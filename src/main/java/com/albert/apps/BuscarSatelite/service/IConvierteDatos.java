package com.albert.apps.BuscarSatelite.service;

public interface IConvierteDatos{
    <T> T obtenerDatos (String json, Class<T> clase);
}
