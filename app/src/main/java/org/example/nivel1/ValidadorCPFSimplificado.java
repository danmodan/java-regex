package org.example.nivel1;

public class ValidadorCPFSimplificado {

    public static void main(String[] args) {

        var entrada = "123.456.789-00";
        var regex = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}";

        /**
         * tal qual o Pattern.matches, é diferente do Matcher.find, ou seja, exige que a 'entrada' inteira seja consumida/capturada pelo motor
         */
        var resultado = entrada.matches(regex);
        System.out.println(String.format("regex '%s' dá match por inteiro com a entrada '%s'? %s", regex, entrada, resultado));

        var regex2 = "\\d{3}\\.\\d{3}\\.\\d{3}-";
        var resultado2 = entrada.matches(regex2);

        System.out.println(String.format("regex '%s' dá match por inteiro com a entrada '%s'? %s", regex2, entrada, resultado2));
    }
}
