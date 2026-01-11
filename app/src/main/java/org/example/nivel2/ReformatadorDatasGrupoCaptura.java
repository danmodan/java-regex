package org.example.nivel2;

import java.util.regex.Pattern;

public class ReformatadorDatasGrupoCaptura {
    public static void main(String[] args) {

        var entrada = "2024-05-30";
        var regex = "(\\d{4})-(\\d{2})-(\\d{2})";

        // cria Pattern
        var pattern = Pattern.compile(regex);

        // cria Matcher
        var matcher = pattern.matcher(entrada);

        /**
         * A 'regex' captura inclusive os dashes '-'. Por isso até ele é substituído.
         * O 'matcher' tem apenas 1 Match com 3 grupos de captura
         * 
         * match 1: 2024-05-30
         * grupo1 : 2024
         * grupo2 : 05
         * grupo3 : 30
         */
        var resultado = matcher.replaceAll("$3/$2/$1");

        System.out.println(String.format("data %s transformada em %s", entrada, resultado));
    }
}
