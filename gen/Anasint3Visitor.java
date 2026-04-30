// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/LF/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint3}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint3Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint3#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint3.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(Anasint3.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by the {@code identList}
	 * labeled alternative in {@link Anasint3#idents}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentList(Anasint3.IdentListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code singleIdent}
	 * labeled alternative in {@link Anasint3#idents}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingleIdent(Anasint3.SingleIdentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#instructions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions(Anasint3.InstructionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition(Anasint3.DefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint3#evaluation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEvaluation(Anasint3.EvaluationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code unaryMinusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryMinusExpression(Anasint3.UnaryMinusExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code timesExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimesExpression(Anasint3.TimesExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code minusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMinusExpression(Anasint3.MinusExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberExpression(Anasint3.NumberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarExpression(Anasint3.VarExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpression(Anasint3.ParenExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlusExpression(Anasint3.PlusExpressionContext ctx);
}