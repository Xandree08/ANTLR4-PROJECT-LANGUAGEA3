package com.linguagema3.eventos;

public class eventosCondicionais {

    public static boolean avaliarCondicao(Object condicao) {
        if (!(condicao instanceof Boolean)) {
            throw new RuntimeException("A condição do SE deve resultar em um valor BOOLEANO.");
        }
        return (Boolean) condicao;
    }
}
