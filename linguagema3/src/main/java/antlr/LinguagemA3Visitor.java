// Generated from LinguagemA3.g4 by ANTLR 4.13.1

package antlr;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link LinguagemA3Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface LinguagemA3Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link LinguagemA3Parser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(LinguagemA3Parser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code declaracaoComAtribuicao}
	 * labeled alternative in {@link LinguagemA3Parser#declaracao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracaoComAtribuicao(LinguagemA3Parser.DeclaracaoComAtribuicaoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code declaracaoSimples}
	 * labeled alternative in {@link LinguagemA3Parser#declaracao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracaoSimples(LinguagemA3Parser.DeclaracaoSimplesContext ctx);
	/**
	 * Visit a parse tree produced by {@link LinguagemA3Parser#atribuicao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtribuicao(LinguagemA3Parser.AtribuicaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link LinguagemA3Parser#tipo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipo(LinguagemA3Parser.TipoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code texto}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTexto(LinguagemA3Parser.TextoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code exprComparacao}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprComparacao(LinguagemA3Parser.ExprComparacaoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code exprAritmetica}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAritmetica(LinguagemA3Parser.ExprAritmeticaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code exprParenteses}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprParenteses(LinguagemA3Parser.ExprParentesesContext ctx);
	/**
	 * Visit a parse tree produced by the {@code inteiro}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInteiro(LinguagemA3Parser.InteiroContext ctx);
	/**
	 * Visit a parse tree produced by the {@code booleano}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleano(LinguagemA3Parser.BooleanoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code incremento}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIncremento(LinguagemA3Parser.IncrementoContext ctx);
	/**
	 * Visit a parse tree produced by the {@code variavel}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariavel(LinguagemA3Parser.VariavelContext ctx);
	/**
	 * Visit a parse tree produced by the {@code decremento}
	 * labeled alternative in {@link LinguagemA3Parser#expressao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecremento(LinguagemA3Parser.DecrementoContext ctx);
	/**
	 * Visit a parse tree produced by {@link LinguagemA3Parser#comando}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComando(LinguagemA3Parser.ComandoContext ctx);
	/**
	 * Visit a parse tree produced by {@link LinguagemA3Parser#estruturaCondicional}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEstruturaCondicional(LinguagemA3Parser.EstruturaCondicionalContext ctx);
	/**
	 * Visit a parse tree produced by {@link LinguagemA3Parser#estruturaRepeticao}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEstruturaRepeticao(LinguagemA3Parser.EstruturaRepeticaoContext ctx);
	/**
	 * Visit a parse tree produced by {@link LinguagemA3Parser#bloco}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloco(LinguagemA3Parser.BlocoContext ctx);
}