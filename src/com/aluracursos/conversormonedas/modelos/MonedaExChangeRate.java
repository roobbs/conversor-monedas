package com.aluracursos.conversormonedas.modelos;

public record MonedaExChangeRate(String base_code,
                                 String target_code,
                                 double conversion_rate,
                                 double conversion_result) {
}
