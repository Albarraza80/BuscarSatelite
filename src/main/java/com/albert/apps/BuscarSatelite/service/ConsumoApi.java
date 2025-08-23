package com.albert.apps.BuscarSatelite.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoApi{

    private String url;

    public ConsumoApi( String url ){
         this.url = url;
    }
    public String obtenerDatos(){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri( URI.create(this.url) )
            .build();

        HttpResponse<String> response;

            try{
                response = client
                    .send( request, HttpResponse.BodyHandlers.ofString() );
            }
            catch( IOException e ){
                throw new RuntimeException( e );
            }
            catch( InterruptedException e ){
                throw new RuntimeException( e );
            }
        return response.body();
    }
}
