package org.example.nivel3;

import java.util.regex.Pattern;

public class Java9Streams {
    public static void main(String[] args) {
        
        var entrada = "COD-123, COD-99X, COD-000, COD-11X";

        var regex = "COD-\\d{2}X";

        // cria Pattern
        var pattern = Pattern.compile(regex);

        // cria Matcher
        var matcher = pattern.matcher(entrada);

        matcher.results().forEach(mr -> System.out.println(mr.group()));
    }
}
