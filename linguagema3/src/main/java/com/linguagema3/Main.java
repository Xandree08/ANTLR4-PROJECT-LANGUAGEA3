package com.linguagema3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import antlr.LinguagemA3Lexer;
import antlr.LinguagemA3Parser;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Lê o código da linguagem A3
            String caminhoCodigo = "codigo.txt"; // pode mudar para outro caminho
            
            String codigo = "INTEIRO soma = 0;\r\n" + //
                                "\r\n" + //
                                "PARA (INTEIRO i = 0; i < 5; i++) {\r\n" + //
                                "    soma = soma + i;\r\n" + //
                                "}";

            System.out.println(" Lendo código do arquivo: " + caminhoCodigo);
            System.out.println("──────────────────────────────");
            System.out.println(codigo);
            System.out.println("──────────────────────────────\n");

    
            LinguagemA3Lexer lexer = new LinguagemA3Lexer(CharStreams.fromString(codigo));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            LinguagemA3Parser parser = new LinguagemA3Parser(tokens);


            InterpretadorVisitor interpretador = new InterpretadorVisitor();
            interpretador.visit(parser.programa());

            System.out.println("\n Memória final:");
            interpretador.getContexto().getEscopoAtual().getTabela()
                    .forEach((nome, valor) -> System.out.println(nome + " = " + valor));

        } catch (Exception e) {
            System.err.println("Erro durante a execução: " + e.getMessage());
            e.printStackTrace();
        }
    }
}