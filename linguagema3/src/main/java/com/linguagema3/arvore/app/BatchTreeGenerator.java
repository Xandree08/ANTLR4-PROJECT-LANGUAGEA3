package com.linguagema3.arvore.app;

import antlr.LinguagemA3Lexer;
import antlr.LinguagemA3Parser;
import com.linguagema3.arvore.dot.ImageGenerator;
import com.linguagema3.arvore.dot.ParseTreeDotGenerator;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.File;
import java.nio.file.*;
import java.util.List;

/**
 * Gera as árvores (DOT e PNG) para todos os arquivos .txt
 * dentro de src/main/resources/examples/
 */
public class BatchTreeGenerator {
    public static void main(String[] args) {
        String pastaExemplos = "src/main/resources/examples";
        File dir = new File(pastaExemplos);

        if (!dir.exists()) {
            System.err.println("❌ Pasta não encontrada: " + pastaExemplos);
            return;
        }

        File[] arquivos = dir.listFiles((d, name) -> name.endsWith(".txt"));
        if (arquivos == null || arquivos.length == 0) {
            System.out.println("⚠️ Nenhum arquivo .txt encontrado em " + pastaExemplos);
            return;
        }

        for (File arquivo : arquivos) {
            try {
                System.out.println("\n📘 Lendo exemplo: " + arquivo.getName());
                String codigo = Files.readString(arquivo.toPath());

                // Lexer e Parser
                CharStream input = CharStreams.fromString(codigo);
                LinguagemA3Lexer lexer = new LinguagemA3Lexer(input);
                CommonTokenStream tokens = new CommonTokenStream(lexer);
                LinguagemA3Parser parser = new LinguagemA3Parser(tokens);

                // Gera árvore sintática
                ParseTree arvore = parser.programa();

                // Nome do arquivo de saída
                String nomeBase = arquivo.getName().replace(".txt", "");
                String nomeArquivo = nomeBase + "_" + System.currentTimeMillis();

                // Gera DOT colorido
                ParseTreeDotGenerator.salvarComoDot(arvore, nomeArquivo);
                System.out.println("✅ DOT gerado: out/trees/" + nomeArquivo + ".dot");

                // Gera PNG
                ImageGenerator.gerarImagem(nomeArquivo);

            } catch (Exception e) {
                System.err.println("❌ Erro ao processar " + arquivo.getName() + ": " + e.getMessage());
            }
        }

        System.out.println("\n🎉 Todas as árvores foram processadas!");
    }
}
