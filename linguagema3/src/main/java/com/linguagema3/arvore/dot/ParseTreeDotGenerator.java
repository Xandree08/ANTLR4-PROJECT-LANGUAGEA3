package com.linguagema3.arvore.dot;

import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Gera árvores sintáticas (.dot) com estilo colorido e diferenciado
 * para blocos, expressões, literais, identificadores e estruturas.
 */
public class ParseTreeDotGenerator {

    public static void salvarComoDot(ParseTree tree, String nomeArquivo) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph ParseTree {\n");
        sb.append("  rankdir=TB;\n");
        sb.append("  node [shape=box, style=filled, fontname=\"Consolas\", fontsize=10];\n");
        sb.append("  bgcolor=\"#1e1e1e\";\n");
        sb.append("  edge [color=\"#dddddd\"];\n");

        AtomicInteger id = new AtomicInteger();
        gerarNos(tree, sb, id, -1);

        sb.append("}\n");

        Path path = Path.of("out/trees/" + nomeArquivo + ".dot");
        Files.createDirectories(path.getParent());
        Files.writeString(path, sb.toString());
    }

    private static int gerarNos(ParseTree tree, StringBuilder sb, AtomicInteger id, int parentId) {
        int currentId = id.incrementAndGet();
        String label = limparTexto(tree.getText());
        String color = corDoNo(tree);
        String fontColor = "#f5f5f5";

        sb.append(String.format(
                "  node%d [label=\"%s\", fillcolor=\"%s\", fontcolor=\"%s\"];\n",
                currentId, label, color, fontColor
        ));

        if (parentId != -1) {
            sb.append(String.format("  node%d -> node%d;\n", parentId, currentId));
        }

        for (int i = 0; i < tree.getChildCount(); i++) {
            gerarNos(tree.getChild(i), sb, id, currentId);
        }

        return currentId;
    }

    private static String corDoNo(ParseTree tree) {
        if (tree instanceof RuleNode) {
            String ruleName = tree.getClass().getSimpleName().toLowerCase();

            if (ruleName.contains("expressao")) return "#007acc";   // azul
            if (ruleName.contains("declaracao")) return "#2d8f2d";  // verde
            if (ruleName.contains("tipo")) return "#9b59b6";        // roxo
            if (ruleName.contains("bloco")) return "#ffb74d";       // laranja
            if (ruleName.contains("estrutura")) return "#f06292";   // rosa
        }

        if (tree instanceof TerminalNode) {
            String text = tree.getText();
            if (text.matches("[0-9]+")) return "#26a69a";           // número
            if (text.startsWith("\"")) return "#42a5f5";            // string
            if (text.equals("VERDADEIRO") || text.equals("FALSO")) return "#e57373"; // booleano
            if (text.equals(";") || text.equals("(") || text.equals(")")) return "#616161"; // símbolo
            return "#90caf9";                                       // identificadores
        }

        return "#9e9e9e"; // padrão
    }

    private static String limparTexto(String text) {
        text = text.replace("\"", "\\\"");
        text = text.replace("\n", "\\n");
        if (text.length() > 25) {
            text = text.substring(0, 25) + "...";
        }
        return text;
    }
}
