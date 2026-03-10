package com.aluracursos.conversormonedas.modelos;

public class Moneda extends ConversorMoneda {
    private static String currencyCode;
    private String base;
    private String target;
    private double rate;
    private double result;


    public Moneda(MonedaExChangeRate monedaConvertida){
        this.base = monedaConvertida.base_code();
        this.target = monedaConvertida.target_code();
        this.rate = monedaConvertida.conversion_rate();
        this.result = monedaConvertida.conversion_result();
    }

    public static String transformCurrency(int curr){
        switch (curr){
            case 1: {
                currencyCode = "MXN";
                break;
            }
            case 2:{
                currencyCode = "BRL";
                break;
            }
            case 3:{
                currencyCode = "COP";
                break;
            }
            case 4:{
                currencyCode = "ARS";
                break;
            }
            case 5:{
                currencyCode = "CNY";
                break;
            }
            case 6:{
                currencyCode = "CHF";
                break;
            }
            case 7:{
                currencyCode = "USD";
                break;
            }
            case 8:{
                currencyCode = "CAD";
                break;
            }
            case 9:{
                currencyCode = "EUR";
                break;
            }
            case 10:{
                currencyCode = "JPY";
                break;
            }
            default: {
                currencyCode = "USD";
            }
        }
        return currencyCode;
    }

    public String toString(){
        return "|-----------------------------|\nMONEDA ACTUAL: " + base + "\nCONVERTIR A: " + target + "\nTIPO DE CAMBIO: $" + rate + "\nRESULTADO: $" + result;
    }
}
