// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/LF/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(Anasint.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#idents}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdents(Anasint.IdentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition(Anasint.DefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#evaluation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEvaluation(Anasint.EvaluationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unaryMinusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryMinusExpression(Anasint.UnaryMinusExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code timesExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimesExpression(Anasint.TimesExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code minusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMinusExpression(Anasint.MinusExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberExpression(Anasint.NumberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarExpression(Anasint.VarExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpression(Anasint.ParenExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlusExpression(Anasint.PlusExpressionContext ctx);
}