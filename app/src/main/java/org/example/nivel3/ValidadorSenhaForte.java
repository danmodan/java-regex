package org.example.nivel3;

import java.util.regex.Pattern;

public class ValidadorSenhaForte {
    public static void main(String[] args) {
        
        /**
         * Pelo menos 8 caracteres.
         * Pelo menos uma letra maiúscula.
         * Pelo menos um número.
         * Pelo menos um caractere especial (!@#$&*).
         * 
         * apenas as 2 primeiras passam.
         * 
         * lookaround não move o ponteiro do motor.
         * // Explicação:
        // ^                 -> Início da string
        // (?=.*[0-9])       -> Lookahead: verifica se existe pelo menos um dígito à frente
        // (?=.*[A-Z])       -> Lookahead: verifica se existe letra maiúscula
        // (?=.*[!@#$&*])    -> Lookahead: verifica caractere especial
        // .{8,}             -> Consome a string se tiver pelo menos 8 caracteres de qualquer tipo
        // $                 -> Fim da string
         */
        var entrada = """
daNil*111
D@nilo11
d@nilo11
daNilo11
d@Niloii
daNil*1""";
        var regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$&*]).{8,}$";

        // cria Pattern
        var pattern = Pattern.compile(regex, Pattern.MULTILINE);

        // cria Matcher
        var matcher = pattern.matcher(entrada);


        while (matcher.find()) {
            System.out.println(matcher.group());
        }

        matcher.reset();

        System.out.println("Total: " + matcher.results().count());
    }
}
