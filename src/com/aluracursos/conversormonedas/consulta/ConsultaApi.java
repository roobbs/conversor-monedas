package com.aluracursos.conversormonedas.consulta;

import com.aluracursos.conversormonedas.modelos.MonedaExChangeRate;
import com.google.gson.*;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaApi {
    public MonedaExChangeRate convierteMoneda(String base, String target, double amount){

        URI api_url = URI.create("https://v6.exchangerate-api.com/v6/"+System.getenv("api_key")+"/pair/"+base+"/"+target+"/"+amount);

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(api_url)
                .build();
        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            return gson.fromJson(json, MonedaExChangeRate.class);
        }
        catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
