package com.dsullon.conversor.calculos;

import com.dsullon.conversor.model.Exchange;
import com.dsullon.conversor.model.ExchangeData;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorMoneda {

    public static String convertir(String base, String target, double importe){

        String apiKey = "138a6aac1553fb30301b0c69";
        String direccion = "https://v6.exchangerate-api.com/v6/" + apiKey +
                "/pair/" + base +"/"+ target + "/"+ importe;

        Gson gson = new GsonBuilder().
                setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                .setPrettyPrinting()
                .create();

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(direccion))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            ExchangeData conversor = gson.fromJson(json, ExchangeData.class);
            Exchange exchange = new Exchange(conversor);
            System.out.println(exchange);
        } catch (IOException | InterruptedException e) {
            System.out.println(e.getMessage());
        } catch (Exception e){
            System.out.println("Ocurrió un error al procesar la solicitud");
        }
        return  "";
    }
}
