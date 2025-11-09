package com.linguagema3.eventos;

/* Todos eventos vão estar conectados ao InterpretadorVisitor */

public class eventosTipos {
    
      /* Essa função vai ser responsavel de pegar o valor do parser que geralmente virá como
       * um texto ou string e converterá esse valor no tipo certo da perspectiva semantica da linguagem JAVA.
       * Então assim por dizer se o tipo for validado como um inteiro ele converter o valor que 
       * está armazenado na variável em texto para numeros inteiros.
       */

      public static Object converter(String tipo, String valorTexto) {
        return switch (tipo) {
            case "INTEIRO" -> Integer.parseInt(valorTexto);
            case "STRING" -> valorTexto.replace("\"", "");
            case "BOOLEANO" -> valorTexto.equals("VERDADEIRO");
            default -> throw new RuntimeException("Tipo desconhecido: " + tipo);
        };
    }

    public static String tipoDe(Object valor) {
        if (valor instanceof Integer) return "INTEIRO";
        if (valor instanceof Boolean) return "BOOLEANO";
        if (valor instanceof String) return "STRING";
        return "DESCONHECIDO";
    }
}
