package com.linguagema3;

import java.util.HashMap;
import java.util.Map;

import com.linguagema3.contexto.ContextoExecucao;
import com.linguagema3.eventos.eventoRepeticao;
import com.linguagema3.eventos.eventosAritmeticos;
import com.linguagema3.eventos.eventosCondicionais;
import com.linguagema3.eventos.eventosTipos;

import antlr.LinguagemA3BaseVisitor;
import antlr.LinguagemA3Parser;

public class InterpretadorVisitor extends LinguagemA3BaseVisitor<Object> {

    private final ContextoExecucao contexto = new ContextoExecucao();

    public ContextoExecucao getContexto() {
        return contexto;
    }

    @Override
    public Object visitDeclaracaoSimples(LinguagemA3Parser.DeclaracaoSimplesContext ctx) {
        String tipo = ctx.tipo().getText();
        String nome = ctx.ID().getText();

        Object valorInicial = eventosTipos.converter(tipo,
                tipo.equals("STRING") ? "\"\"" : tipo.equals("BOOLEANO") ? "FALSO" : "0");

        contexto.atribuir(nome, valorInicial);
        System.out.println(tipo + " " + nome + " inicializado com " + valorInicial);
        return null;
    }

    @Override
    public Object visitDeclaracaoComAtribuicao(LinguagemA3Parser.DeclaracaoComAtribuicaoContext ctx) {
        String nome = ctx.ID().getText();
        Object valor = visit(ctx.expressao());

        if (valor instanceof String str && str.startsWith("\"") && str.endsWith("\"")) {
            valor = str.substring(1, str.length() - 1);
        }
        contexto.declarar(nome, valor);
        System.out.println("🔸 " + nome + " = " + valor);
        return null;
    }

    @Override
    public Object visitInteiro(LinguagemA3Parser.InteiroContext ctx) {
        return eventosTipos.converter("INTEIRO", ctx.INT().getText());
    }

    @Override
    public Object visitTexto(LinguagemA3Parser.TextoContext ctx) {
        return eventosTipos.converter("STRING", ctx.STRING().getText());
    }

    @Override
    public Object visitBooleano(LinguagemA3Parser.BooleanoContext ctx) {
        return eventosTipos.converter("BOOLEANO", ctx.BOOLEAN().getText());
    }

    @Override
    public Object visitVariavel(LinguagemA3Parser.VariavelContext ctx) {
        String nome = ctx.ID().getText();
        return contexto.obter(nome);
    }

    // Aritméticos

    @Override
    public Object visitExprAritmetica(LinguagemA3Parser.ExprAritmeticaContext ctx) {
        Object esquerda = visit(ctx.expressao(0));
        Object direita = visit(ctx.expressao(1));
        String op = ctx.getChild(1).getText();

        return eventosAritmeticos.operar(esquerda, op, direita);
    }

    // Condicionais

    @Override
    public Object visitExprComparacao(LinguagemA3Parser.ExprComparacaoContext ctx) {
        Object esquerda = visit(ctx.expressao(0));
        Object direita = visit(ctx.expressao(1));
        String op = ctx.getChild(1).getText();

        switch (op) {
            case "==":
                return esquerda.equals(direita);
            case "!=":
                return !esquerda.equals(direita);
            case ">":
                return ((int) esquerda) > ((int) direita);
            case "<":
                return ((int) esquerda) < ((int) direita);
            case ">=":
                return ((int) esquerda) >= ((int) direita);
            case "<=":
                return ((int) esquerda) <= ((int) direita);
            default:
                throw new RuntimeException("Operador desconhecido: " + op);
        }
    }

    @Override
    public Object visitEstruturaCondicional(LinguagemA3Parser.EstruturaCondicionalContext ctx) {
        Object condicao = visit(ctx.expressao());
        boolean resultado = eventosCondicionais.avaliarCondicao(condicao);

        if (resultado) {
            contexto.novoEscopo();
            visit(ctx.bloco(0)); 
            contexto.sairEscopo();
        } else if (ctx.bloco().size() > 1) {
            contexto.novoEscopo();
            visit(ctx.bloco(1)); 
            contexto.sairEscopo();
        }

        return null;
    }

    @Override
    public Object visitAtribuicao(LinguagemA3Parser.AtribuicaoContext ctx) {
        String nome = ctx.ID().getText();
        Object valor = visit(ctx.expressao());
        contexto.atribuir(nome, valor);
        System.out.println(nome + " = " + valor);
        return null;
    }

    @Override

    public Object visitIncremento(LinguagemA3Parser.IncrementoContext ctx) {
        String nome = ctx.ID().getText();
        Object valor = contexto.obter(nome);

        if (valor instanceof Integer v) {
            int novoValor = v + 1;
            contexto.atribuir(nome, novoValor);
            System.out.println("🔺 " + nome + " = " + novoValor);
            return novoValor;
        } else {
            throw new RuntimeException("Operador ++ só pode ser usado em INTEIROS.");
        }
    }

    @Override
    public Object visitDecremento(LinguagemA3Parser.DecrementoContext ctx) {
        String nome = ctx.ID().getText();
        Object valor = contexto.obter(nome);

        if (valor instanceof Integer v) {
            int novoValor = v - 1;
            contexto.atribuir(nome, novoValor);
            System.out.println("🔻 " + nome + " = " + novoValor);
            return novoValor;
        } else {
            throw new RuntimeException("Operador -- só pode ser usado em INTEIROS.");
        }
    }

    @Override
    public Object visitBloco(LinguagemA3Parser.BlocoContext ctx) {
        // declarações no bloco (ex: INTEIRO x = 0;)
        if (ctx.declaracao() != null) {
            for (var d : ctx.declaracao()) {
                visit(d);
            }
        }

        // atribuições (ex: soma = soma + i;)
        if (ctx.atribuicao() != null) {
            for (var a : ctx.atribuicao()) {
                visit(a);
            }
        }

        // expressões soltas terminadas em ; (ex: i++;)
        if (ctx.expressao() != null) {
            for (var e : ctx.expressao()) {
                visit(e);
            }
        }

        // comandos (SE, PARA, etc.)
        if (ctx.comando() != null) {
            for (var cmd : ctx.comando()) {
                visit(cmd);
            }
        }

        return null;
    }

    @Override
    public Object visitEstruturaRepeticao(LinguagemA3Parser.EstruturaRepeticaoContext ctx) {
        eventoRepeticao.executarPara(ctx, this, contexto);
        return null;
    }
}
