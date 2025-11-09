// Generated from LinguagemA3.g4 by ANTLR 4.13.1

package antlr;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link LinguagemA3Parser}.
 */
public interface LinguagemA3Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link LinguagemA3Parser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(LinguagemA3Parser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link LinguagemA3Parser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(LinguagemA3Parser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code declaracaoComAtribuicao}
	 * labeled alternative in {@link LinguagemA3Parser#declaracao}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracaoComAtribuicao(LinguagemA3Parser.DeclaracaoComAtribuicaoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code declaracaoComAtribuicao}
	 * labeled alternative in {@link LinguagemA3Parser#declaracao}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracaoComAtribuicao(LinguagemA3Parser.DeclaracaoComAtribuicaoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code declaracaoSimples}
	 * labeled alternative in {@link LinguagemA3Parser#declaracao}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracaoSimples(LinguagemA3Parser.DeclaracaoSimplesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code declaracaoSimples}
	 * labeled alternative in {@link LinguagemA3Parser#declaracao}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracaoSimples(LinguagemA3Parser.DeclaracaoSimplesContext ctx);
	/**
	 * Enter a parse tree produced by {@link LinguagemA3Parser#atribuicao}.
	 * @param ctx the parse tree
	 */
	void enterAtribuicao(LinguagemA3Parser.AtribuicaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link LinguagemA3Parser#atribuicao}.
	 * @param ctx the parse tree
	 */
	void exitAtribuicao(LinguagemA3Parser.AtribuicaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link LinguagemA3Parser#tipo}.
	 * @param ctx the parse tree
	 */
	void enterTipo(LinguagemA3Parser.TipoContext ctx);
	/**
	 * Exit a parse tree produced by {@link LinguagemA3Parser#tipo}.
	 * @param ctx the parse tree
	 */
	void exitTipo(LinguagemA3Parser.TipoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code texto}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterTexto(LinguagemA3Parser.TextoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code texto}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitTexto(LinguagemA3Parser.TextoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code exprComparacao}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterExprComparacao(LinguagemA3Parser.ExprComparacaoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code exprComparacao}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitExprComparacao(LinguagemA3Parser.ExprComparacaoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code exprAritmetica}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterExprAritmetica(LinguagemA3Parser.ExprAritmeticaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code exprAritmetica}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitExprAritmetica(LinguagemA3Parser.ExprAritmeticaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code exprParenteses}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterExprParenteses(LinguagemA3Parser.ExprParentesesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code exprParenteses}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitExprParenteses(LinguagemA3Parser.ExprParentesesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code inteiro}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterInteiro(LinguagemA3Parser.InteiroContext ctx);
	/**
	 * Exit a parse tree produced by the {@code inteiro}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitInteiro(LinguagemA3Parser.InteiroContext ctx);
	/**
	 * Enter a parse tree produced by the {@code booleano}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterBooleano(LinguagemA3Parser.BooleanoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code booleano}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitBooleano(LinguagemA3Parser.BooleanoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code incremento}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterIncremento(LinguagemA3Parser.IncrementoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code incremento}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitIncremento(LinguagemA3Parser.IncrementoContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variavel}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterVariavel(LinguagemA3Parser.VariavelContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variavel}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitVariavel(LinguagemA3Parser.VariavelContext ctx);
	/**
	 * Enter a parse tree produced by the {@code decremento}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterDecremento(LinguagemA3Parser.DecrementoContext ctx);
	/**
	 * Exit a parse tree produced by the {@code decremento}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitDecremento(LinguagemA3Parser.DecrementoContext ctx);
	/**
	 * Enter a parse tree produced by {@link LinguagemA3Parser#comando}.
	 * @param ctx the parse tree
	 */
	void enterComando(LinguagemA3Parser.ComandoContext ctx);
	/**
	 * Exit a parse tree produced by {@link LinguagemA3Parser#comando}.
	 * @param ctx the parse tree
	 */
	void exitComando(LinguagemA3Parser.ComandoContext ctx);
	/**
	 * Enter a parse tree produced by {@link LinguagemA3Parser#estruturaCondicional}.
	 * @param ctx the parse tree
	 */
	void enterEstruturaCondicional(LinguagemA3Parser.EstruturaCondicionalContext ctx);
	/**
	 * Exit a parse tree produced by {@link LinguagemA3Parser#estruturaCondicional}.
	 * @param ctx the parse tree
	 */
	void exitEstruturaCondicional(LinguagemA3Parser.EstruturaCondicionalContext ctx);
	/**
	 * Enter a parse tree produced by {@link LinguagemA3Parser#estruturaRepeticao}.
	 * @param ctx the parse tree
	 */
	void enterEstruturaRepeticao(LinguagemA3Parser.EstruturaRepeticaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link LinguagemA3Parser#estruturaRepeticao}.
	 * @param ctx the parse tree
	 */
	void exitEstruturaRepeticao(LinguagemA3Parser.EstruturaRepeticaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link LinguagemA3Parser#bloco}.
	 * @param ctx the parse tree
	 */
	void enterBloco(LinguagemA3Parser.BlocoContext ctx);
	/**
	 * Exit a parse tree produced by {@link LinguagemA3Parser#bloco}.
	 * @param ctx the parse tree
	 */
	void exitBloco(LinguagemA3Parser.BlocoContext ctx);
}