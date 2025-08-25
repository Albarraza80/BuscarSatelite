package com.albert.apps.BuscarSatelite;

import com.albert.apps.BuscarSatelite.model.DTO.SateliteDTO;
import com.albert.apps.BuscarSatelite.service.ConvierteDatos;
import com.albert.apps.BuscarSatelite.service.UrlBuilder;
import com.albert.apps.BuscarSatelite.service.ConsumoApi;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class BuscarSatelite{

	static ObjectMapper mapper = new ObjectMapper();

	public static void main(String[] args)
        throws JsonProcessingException{
		SpringApplication.run( BuscarSatelite.class, args);
		String latitud;
		String longitud;
		String json;
		ConvierteDatos convierteDatos = new ConvierteDatos();
		Scanner leer = new Scanner( System.in );

		System.out.print( "Escriba la latitud \n " + "> " );
		latitud = leer.nextLine();
		System.out.print( "Escriba la longitud \n " + "> " );
		longitud = leer.next();
		UrlBuilder urlBuilder = new UrlBuilder(latitud.trim(), longitud.trim());
		String url = urlBuilder.urlGenerate();
		ConsumoApi consumoApi = new ConsumoApi(url);
		json = consumoApi.obtenerDatos();
		System.out.println(json);
		SateliteDTO[] datos =  convierteDatos.obtenerDatos( json, SateliteDTO[].class );
		String datosJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString( datos );
		System.out.println(datosJson);
	}

}
