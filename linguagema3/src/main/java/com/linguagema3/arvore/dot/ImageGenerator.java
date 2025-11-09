package com.linguagema3.arvore.dot;

import java.io.File;
import java.io.IOException;

/**
 * Executa o Graphviz (dot.exe) para gerar imagem PNG a partir do arquivo DOT.
 * Esta versão usa o caminho absoluto do executável para evitar erro de PATH.
 */
public class ImageGenerator {

    // ⚠️ COLE AQUI o caminho completo do seu dot.exe entre aspas:
    private static final String GRAPHVIZ_PATH = "C:\\Program Files (x86)\\Graphviz\\bin\\dot.exe";

    public static void gerarImagem(String nomeArquivoDot) {
        try {
            String inputPath = "out/trees/" + nomeArquivoDot + ".dot";
            String outputPath = "out/trees/" + nomeArquivoDot + ".png";

            File dotExe = new File(GRAPHVIZ_PATH);
            if (!dotExe.exists()) {
                System.err.println("❌ Graphviz não encontrado em: " + GRAPHVIZ_PATH);
                return;
            }

            ProcessBuilder pb = new ProcessBuilder(
                    GRAPHVIZ_PATH, "-Tpng", inputPath, "-o", outputPath
            );

            pb.redirectErrorStream(true);
            pb.directory(new File(".")); // executa no diretório atual

            Process p = pb.start();
            int exitCode = p.waitFor();

            if (exitCode == 0) {
                System.out.println("✅ Imagem gerada com sucesso: " + outputPath);
            } else {
                System.err.println("❌ Erro ao gerar imagem (exitCode=" + exitCode + ")");
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("❌ Erro ao gerar imagem: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
