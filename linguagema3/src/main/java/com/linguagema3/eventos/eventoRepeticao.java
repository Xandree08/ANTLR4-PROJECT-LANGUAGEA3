package com.linguagema3.eventos;

import antlr.LinguagemA3Parser;

import com.linguagema3.InterpretadorVisitor;
import com.linguagema3.contexto.ContextoExecucao;


public class eventoRepeticao {

    public static void executarPara(
            LinguagemA3Parser.EstruturaRepeticaoContext ctx,
            InterpretadorVisitor visitor,
            ContextoExecucao contexto) {

        visitor.visit(ctx.declaracao());

        while (avaliarCondicao(visitor.visit(ctx.expressao(0)))) {
            visitor.visit(ctx.bloco());
            visitor.visit(ctx.expressao(1));
        }
    }

    public static boolean avaliarCondicao(Object condicao) {
        if (!(condicao instanceof Boolean)) {
            throw new RuntimeException("A condição do PARA deve resultar em um valor BOOLEANO.");
        }
        return (Boolean) condicao;
    }
}
