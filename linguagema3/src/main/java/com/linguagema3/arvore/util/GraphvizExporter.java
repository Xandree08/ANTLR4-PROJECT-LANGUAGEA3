package com.linguagema3.arvore.util;

import guru.nidi.graphviz.engine.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GraphvizExporter {
    public static void gerarImagem(String caminhoDot, String caminhoPng) {
        try {
            String dotContent = Files.readString(Paths.get(caminhoDot));

            // Renderiza o arquivo DOT em PNG
            Graphviz.fromString(dotContent)
                    .render(Format.PNG)
                    .toFile(new File(caminhoPng));

            System.out.println("✅ Imagem renderizada com sucesso: " + caminhoPng);

        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar imagem a partir do DOT: " + e.getMessage(), e);
        }
    }
}
