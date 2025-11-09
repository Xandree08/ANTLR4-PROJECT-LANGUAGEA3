package com.linguagema3.eventos;

public class eventosAritmeticos {

   public static Object operar(Object esquerda, String operador, Object direita) {
        if (!(esquerda instanceof Integer) || !(direita instanceof Integer)) {
            throw new RuntimeException("Operações aritméticas só são permitidas entre INTEIROS.");
        }

        int a = (int) esquerda;
        int b = (int) direita;

        return switch (operador) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) throw new RuntimeException("Divisão por zero não permitida!");
                yield a / b;
            }
            case "%" -> a % b;
            default -> throw new RuntimeException("Operador aritmético desconhecido: " + operador);
        };
    }
}