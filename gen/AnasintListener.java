// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/LF/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#idents}.
	 * @param ctx the parse tree
	 */
	void enterIdents(Anasint.IdentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#idents}.
	 * @param ctx the parse tree
	 */
	void exitIdents(Anasint.IdentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#definition}.
	 * @param ctx the parse tree
	 */
	void enterDefinition(Anasint.DefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#definition}.
	 * @param ctx the parse tree
	 */
	void exitDefinition(Anasint.DefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#evaluation}.
	 * @param ctx the parse tree
	 */
	void enterEvaluation(Anasint.EvaluationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#evaluation}.
	 * @param ctx the parse tree
	 */
	void exitEvaluation(Anasint.EvaluationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code unaryMinusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryMinusExpression(Anasint.UnaryMinusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code unaryMinusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryMinusExpression(Anasint.UnaryMinusExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code timesExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterTimesExpression(Anasint.TimesExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code timesExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitTimesExpression(Anasint.TimesExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code minusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterMinusExpression(Anasint.MinusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code minusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitMinusExpression(Anasint.MinusExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterNumberExpression(Anasint.NumberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitNumberExpression(Anasint.NumberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterVarExpression(Anasint.VarExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitVarExpression(Anasint.VarExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterParenExpression(Anasint.ParenExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitParenExpression(Anasint.ParenExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void enterPlusExpression(Anasint.PlusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link Anasint#expression}.
	 * @param ctx the parse tree
	 */
	void exitPlusExpression(Anasint.PlusExpressionContext ctx);
}