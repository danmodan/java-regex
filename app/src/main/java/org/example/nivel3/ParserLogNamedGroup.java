package org.example.nivel3;

import java.util.regex.Pattern;

public class ParserLogNamedGroup {
    public static void main(String[] args) {

        var entrada = """
[INFO] 2024-01-09 - User 'admin' logged in.
[DEBUG] 2025-01-09 - blabla blabla.""";

        var regex = ".*\\[(?<level>\\w+?)].*(?<date>\\d{4}-\\d{2}-\\d{2}).*(?<msg>(?<= - ).+)";

        // cria Pattern
        var pattern = Pattern.compile(regex, Pattern.MULTILINE);

        // cria Matcher
        var matcher = pattern.matcher(entrada);

        var resultado = matcher.replaceAll(m -> String.format("Nivel (%s), Data %s e Mensagem %s", m.group("level"), m.group("date"), m.group("msg")));

        
        System.out.println("Resultado: \n" + resultado);
    
    }
}
