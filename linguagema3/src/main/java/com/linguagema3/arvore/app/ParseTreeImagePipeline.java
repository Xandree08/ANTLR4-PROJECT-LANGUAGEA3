package com.linguagema3.arvore.app;

import antlr.LinguagemA3Lexer;
import antlr.LinguagemA3Parser;
import com.linguagema3.arvore.dot.ParseTreeDotGenerator;
import com.linguagema3.arvore.dot.ImageGenerator;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Gera arquivos DOT e PNG da árvore sintática a partir do código-fonte.
 */
public class ParseTreeImagePipeline {
    public static void main(String[] args) {
        try {
            // Caminho do arquivo com o código fonte
            String caminhoCodigo = "codigo.txt";
            String codigo = Files.readString(Paths.get(caminhoCodigo));

            System.out.println("📘 Lendo código do arquivo: " + caminhoCodigo);
            System.out.println("──────────────────────────────");
            System.out.println(codigo);
            System.out.println("──────────────────────────────");

            // Lexer e Parser
            CharStream input = CharStreams.fromString(codigo);
            LinguagemA3Lexer lexer = new LinguagemA3Lexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            LinguagemA3Parser parser = new LinguagemA3Parser(tokens);

            // Gera árvore sintática
            ParseTree arvore = parser.programa();

            // Nome do arquivo com timestamp
            String nomeArquivo = "arvore_" + System.currentTimeMillis();

            // Diretório de saída
            new File("out/trees").mkdirs();

            // Gera DOT colorido
            ParseTreeDotGenerator.salvarComoDot(arvore, nomeArquivo);
            System.out.println("✅ Arquivo DOT válido gerado em: out/trees/" + nomeArquivo + ".dot");

            // Gera imagem PNG via Graphviz (dot.exe)
            ImageGenerator.gerarImagem(nomeArquivo);

            System.out.println("🖼️  Imagem gerada: out/trees/" + nomeArquivo + ".png");

        } catch (Exception e) {
            System.err.println("❌ Erro ao gerar árvore: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
