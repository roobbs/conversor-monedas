package com.aluracursos.conversormonedas.menus;

public class Menu {
    public static void mostrarMenuInicial() {
         System.out.println("""
                ******************************************************
                 **** Digite el numero de la opcion deseada ****
                1) Cambiar moneda
                2) Consultar Historial de conversiones
                3) Salir
                ******************************************************
                """);
    }

    public static void mostrarMenuMonedas(){
        System.out.println("""
                ******************************************************
                1) (MXN) Peso Mexicano
                2) (BRL) Real Brasileno
                3) (COP) Peso Colombiano
                4) (ARS) Peso Argentino
                5) (CNY) Renminbi Chino
                6) (CHF) Franco Suizo
                7) (USD) Dolar Americano
                8) (CAD) Dolar Canadiense
                9) (EUR) Euro
                10) (JPY) Yen Japones
                0) Salir
                ******************************************************
                """);
    }
}
