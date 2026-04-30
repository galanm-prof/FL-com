// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/LF/src/Anasint3.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint3}.
 */
public interface Anasint3Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint3#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint3.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint3.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint3.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint3.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code identList}
	 * labeled alternative in {@link Anasint3#idents}.
	 * @param ctx the parse tree
	 */
	void enterIdentList(Anasint3.IdentListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code identList}
	 * labeled alternative in {@link Anasint3#idents}.
	 * @param ctx the parse tree
	 */
	void exitIdentList(Anasint3.IdentListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code singleIdent}
	 * labeled alternative in {@link Anasint3#idents}.
	 * @param ctx the parse tree
	 */
	void enterSingleIdent(Anasint3.SingleIdentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code singleIdent}
	 * labeled alternative in {@link Anasint3#idents}.
	 * @param ctx the parse tree
	 */
	void exitSingleIdent(Anasint3.SingleIdentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(Anasint3.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(Anasint3.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#definition}.
	 * @param ctx the parse tree
	 */
	void enterDefinition(Anasint3.DefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#definition}.
	 * @param ctx the parse tree
	 */
	void exitDefinition(Anasint3.DefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint3#evaluation}.
	 * @param ctx the parse tree
	 */
	void enterEvaluation(Anasint3.EvaluationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint3#evaluation}.
	 * @param ctx the parse tree
	 */
	void exitEvaluation(Anasint3.EvaluationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code unaryMinusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryMinusExpression(Anasint3.UnaryMinusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code unaryMinusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryMinusExpression(Anasint3.UnaryMinusExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code timesExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterTimesExpression(Anasint3.TimesExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code timesExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitTimesExpression(Anasint3.TimesExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code minusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterMinusExpression(Anasint3.MinusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code minusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitMinusExpression(Anasint3.MinusExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterNumberExpression(Anasint3.NumberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitNumberExpression(Anasint3.NumberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code varExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterVarExpression(Anasint3.VarExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code varExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitVarExpression(Anasint3.VarExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterParenExpression(Anasint3.ParenExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitParenExpression(Anasint3.ParenExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void enterPlusExpression(Anasint3.PlusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link Anasint3#expression}.
	 * @param ctx the parse tree
	 */
	void exitPlusExpression(Anasint3.PlusExpressionContext ctx);
}