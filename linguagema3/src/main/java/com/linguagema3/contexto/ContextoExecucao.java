package com.linguagema3.contexto;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class ContextoExecucao {
    private final Deque<Memoria> pilha = new ArrayDeque<>();

    public ContextoExecucao() {
        pilha.push(new Memoria()); // Escopo global
    }

    public void novoEscopo() {
        pilha.push(new Memoria());
    }

    public void sairEscopo() {
        pilha.pop();
    }

    public void atribuir(String nome, Object valor) {
        for (Memoria escopo : pilha) {
            if (escopo.existe(nome)) {
                escopo.atribuir(nome, valor);
                return;
            }
        }
        pilha.peek().atribuir(nome, valor);
    }

    public Object obter(String nome) {
        for (Memoria escopo : pilha) {
            if (escopo.existe(nome)) {
                return escopo.obter(nome);
            }
        }
        throw new RuntimeException("Variável não encontrada: " + nome);
    }

    public Memoria getEscopoAtual() {
        return pilha.peek();
    }

    public boolean variavelExiste(String nome) {
        for (Memoria escopo : pilha) {
            if (escopo.existe(nome)) {
                return true;
            }
        }
        return false;
    }

    public void declarar(String nome, Object valor) {
        pilha.peek().atribuir(nome, valor);
    }

    public void definirVariavel(String nome, Object valor) {
        atribuir(nome, valor);
    }

    public void imprimirEstado() {
        System.out.println("=== ESTADO ATUAL ===");
        int nivel = pilha.size() - 1;
        for (Memoria escopo : pilha) {
            System.out.println("Escopo " + nivel + ": " + escopo);
            nivel--;
        }
    }
}
