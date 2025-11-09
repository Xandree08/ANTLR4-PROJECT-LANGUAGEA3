package com.linguagema3.arvore.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHelper {

    public static String lerArquivo(String caminho) throws IOException {
        return Files.readString(Path.of(caminho));
    }
}
