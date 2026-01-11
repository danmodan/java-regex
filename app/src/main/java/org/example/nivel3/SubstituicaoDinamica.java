package org.example.nivel3;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SubstituicaoDinamica {
    public static void main(String[] args) {
        
        var entrada = "O livro custa $10.00 e o caderno custa $5.50.";

        var regex = "(\\$)(\\d+\\.*\\d*)";

        // cria Pattern
        var pattern = Pattern.compile(regex, Pattern.MULTILINE);

        // cria Matcher
        var matcher = pattern.matcher(entrada);

        NumberFormat brCurrencyFormatter = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));
        var five = new BigDecimal("5");

        var sb = new StringBuilder();
        while(matcher.find()) {

            var value = new BigDecimal(matcher.group(2)).multiply(five);
            String format = brCurrencyFormatter.format(value);

            /**
             * Note o uso da Matcher.quoteReplacement para escapar o $ do R$
             */
            matcher.appendReplacement(sb, Matcher.quoteReplacement(format));
        }

        matcher.appendTail(sb);

        System.out.println(sb.toString());
    }
}
