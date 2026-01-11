package org.example.nivel3;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class AsNuancesMatch {
    public static void main(String[] args) {

        var textPerRegex = List.of(
            Map.entry("exit", "exit"), // matches true ; lookingAt true
            Map.entry("exit now", "exit"), // matches false ; lookingAt true
            Map.entry("list users", "list.*") // matches true ; lookingAt true
        );

        for(var entry : textPerRegex) {

            var pattern = Pattern.compile(entry.getValue());
            var matcher = pattern.matcher(entry.getKey());
            System.out.println(String.format("matches: %s - lookingAt: %s", matcher.matches(), matcher.lookingAt()));
        }
    }
}
