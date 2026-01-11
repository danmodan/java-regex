package org.example.nivel3;

import java.util.regex.Pattern;

public class IndicesCaseInsensitive {
    public static void main(String[] args) {

        var entrada = "O sistema apresentou um Erro crítico. Consulte o log de eRRo.";

        var regex = "erro";

        // cria Pattern
        var pattern = Pattern.compile(regex, Pattern.MULTILINE | Pattern.CASE_INSENSITIVE);

        // cria Matcher
        var matcher = pattern.matcher(entrada);

        int counter = 0;
        while (matcher.find()) {

            System.out.println(String.format("%d) start: %d, end: %d == %s", ++counter, matcher.start(), matcher.end(),
                    matcher.group(0)));
        }
    }
}
