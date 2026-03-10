package com.aluracursos.conversormonedas.modelos;

import com.aluracursos.conversormonedas.consulta.ConsultaApi;

import java.util.ArrayList;

public class ConversorMoneda {

    private final ArrayList<Moneda> listaDeConversiones;

    public ConversorMoneda(){
        this.listaDeConversiones = new ArrayList<>();
    }

    public void convertirMoneda(String baseCurrency, String targetCurrency, double amount){
        ConsultaApi consulta = new ConsultaApi();
        MonedaExChangeRate monedaRecord = consulta.convierteMoneda(baseCurrency, targetCurrency, amount);
        Moneda nuevaMonedaConvertida = new Moneda(monedaRecord);
        crearListaDeConversiones(nuevaMonedaConvertida);
        System.out.println(nuevaMonedaConvertida);
    }

    public ArrayList<Moneda> getListaDeConversiones(){
        return listaDeConversiones;
    }

    public void crearListaDeConversiones(Moneda nuevaConversion){
        listaDeConversiones.add(nuevaConversion);
    }
}
