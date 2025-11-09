package com.linguagema3.contexto;

import java.util.HashMap;
import java.util.Map;

public class Memoria {
    private final Map<String, Object> tabela = new HashMap<>();

    public void atribuir(String nome, Object valor) {
        tabela.put(nome, valor);
    }

    public Object obter(String nome) {
        if (!tabela.containsKey(nome)) {
            throw new RuntimeException("Variável não declarada: " + nome);
        }
        return tabela.get(nome);
    }

    public boolean existe(String nome) {
        return tabela.containsKey(nome);
    }

    public Map<String, Object> getTabela() {
        return tabela;
    }

    
}
