// Generated from Syudent-intliJ/src/grammar/SimpleLang.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link SimpleLangParser}.
 */
public interface SimpleLangListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(SimpleLangParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(SimpleLangParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#main}.
	 * @param ctx the parse tree
	 */
	void enterMain(SimpleLangParser.MainContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#main}.
	 * @param ctx the parse tree
	 */
	void exitMain(SimpleLangParser.MainContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterStmt(SimpleLangParser.StmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitStmt(SimpleLangParser.StmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(SimpleLangParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(SimpleLangParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#varDec}.
	 * @param ctx the parse tree
	 */
	void enterVarDec(SimpleLangParser.VarDecContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#varDec}.
	 * @param ctx the parse tree
	 */
	void exitVarDec(SimpleLangParser.VarDecContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintStmt(SimpleLangParser.PrintStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintStmt(SimpleLangParser.PrintStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#assign}.
	 * @param ctx the parse tree
	 */
	void enterAssign(SimpleLangParser.AssignContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#assign}.
	 * @param ctx the parse tree
	 */
	void exitAssign(SimpleLangParser.AssignContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(SimpleLangParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(SimpleLangParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(SimpleLangParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(SimpleLangParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#funcCall}.
	 * @param ctx the parse tree
	 */
	void enterFuncCall(SimpleLangParser.FuncCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#funcCall}.
	 * @param ctx the parse tree
	 */
	void exitFuncCall(SimpleLangParser.FuncCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link SimpleLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpr(SimpleLangParser.PrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link SimpleLangParser#primaryExpr}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpr(SimpleLangParser.PrimaryExprContext ctx);
}