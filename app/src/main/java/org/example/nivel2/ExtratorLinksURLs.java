package org.example.nivel2;

import java.util.regex.Pattern;

public class ExtratorLinksURLs {
    public static void main(String[] args) {

        var entrada = "<a href=\"http://google.com\">Google</a> e <a href=\"https://www.java.com\">Java</a>";
        var regex = "href=\"(.*?)\"";

        // cria Pattern
        var pattern = Pattern.compile(regex);

        // cria Matcher
        var matcher = pattern.matcher(entrada);

        System.out.println(String.format("URLs extraídas de %s", entrada));

        /**
         * a 'regex' acha 2 matchers. Cada matcher tem 1 grupo de captura
         * Matcher 1: href="http://google.com" ; Grupo 1: http://google.com
         * Matcher 2: href="https://www.java.com" ; Grupo 1: https://www.java.com
         */
        int counter = 0;
        while (matcher.find()) {
            System.out.println(String.format("Matcher %d, Grupo 1: %s", ++counter, matcher.group(1)));
        }
    }
}
