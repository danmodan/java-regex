package org.example.nivel1;

import java.util.Arrays;

public class QuebrandoUmaListaCSV {
    
    public static void main(String[] args) {

        var entrada = "Maçã, Banana , Uva,   Laranja";
        var regex = ",\\s+";

        /**
         * existe o método sobrecarga 'split(regex, limit)'. Permite limitar a quantidade de quebras da 'entrada' frente ao 'regex'.
         */
        var resultado = entrada.split(regex);
        System.out.println(String.format("Antes: %s\ndepois da quebra em array: arraySize: %d array: %s", entrada, resultado.length, Arrays.toString(resultado)));


        var resultado2 = entrada.split(regex, 2);
        System.out.println(String.format("resultado limitado em 2: arraySize: %d array: %s <<< segundo item é uma string contendo espaços em branco", resultado2.length, Arrays.toString(resultado2)));
    }
}
