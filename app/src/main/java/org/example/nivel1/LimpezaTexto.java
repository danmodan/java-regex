package org.example.nivel1;

public class LimpezaTexto {
    
    public static void main(String[] args) {
        
        var entrada = "Java    é  muito   legal.";
        var regex = "\\s{2,}";

        var resultado = entrada.replaceAll(regex, " ");
        System.out.println(String.format("Antes: %s\nLimpado espaço em branco duplicado: %s", entrada, resultado));
    }
}
