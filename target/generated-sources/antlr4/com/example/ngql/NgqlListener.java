// Generated from com/example/ngql/Ngql.g4 by ANTLR 4.13.1
package com.example.ngql;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link NgqlParser}.
 */
public interface NgqlListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link NgqlParser#ngql}.
	 * @param ctx the parse tree
	 */
	void enterNgql(NgqlParser.NgqlContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#ngql}.
	 * @param ctx the parse tree
	 */
	void exitNgql(NgqlParser.NgqlContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(NgqlParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(NgqlParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#matchClause}.
	 * @param ctx the parse tree
	 */
	void enterMatchClause(NgqlParser.MatchClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#matchClause}.
	 * @param ctx the parse tree
	 */
	void exitMatchClause(NgqlParser.MatchClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#pattern}.
	 * @param ctx the parse tree
	 */
	void enterPattern(NgqlParser.PatternContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#pattern}.
	 * @param ctx the parse tree
	 */
	void exitPattern(NgqlParser.PatternContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#nodePattern}.
	 * @param ctx the parse tree
	 */
	void enterNodePattern(NgqlParser.NodePatternContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#nodePattern}.
	 * @param ctx the parse tree
	 */
	void exitNodePattern(NgqlParser.NodePatternContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void enterWhereClause(NgqlParser.WhereClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void exitWhereClause(NgqlParser.WhereClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#returnClause}.
	 * @param ctx the parse tree
	 */
	void enterReturnClause(NgqlParser.ReturnClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#returnClause}.
	 * @param ctx the parse tree
	 */
	void exitReturnClause(NgqlParser.ReturnClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#expressionList}.
	 * @param ctx the parse tree
	 */
	void enterExpressionList(NgqlParser.ExpressionListContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#expressionList}.
	 * @param ctx the parse tree
	 */
	void exitExpressionList(NgqlParser.ExpressionListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Multiplicative}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicative(NgqlParser.MultiplicativeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Multiplicative}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicative(NgqlParser.MultiplicativeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Additive}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAdditive(NgqlParser.AdditiveContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Additive}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAdditive(NgqlParser.AdditiveContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Or}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOr(NgqlParser.OrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Or}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOr(NgqlParser.OrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code And}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAnd(NgqlParser.AndContext ctx);
	/**
	 * Exit a parse tree produced by the {@code And}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAnd(NgqlParser.AndContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterRelational(NgqlParser.RelationalContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitRelational(NgqlParser.RelationalContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AtomExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAtomExpr(NgqlParser.AtomExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AtomExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAtomExpr(NgqlParser.AtomExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(NgqlParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(NgqlParser.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Variable}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterVariable(NgqlParser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Variable}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitVariable(NgqlParser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropAccess}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterPropAccess(NgqlParser.PropAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropAccess}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitPropAccess(NgqlParser.PropAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IntegerLiteral}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterIntegerLiteral(NgqlParser.IntegerLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IntegerLiteral}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitIntegerLiteral(NgqlParser.IntegerLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringLiteralExpr}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterStringLiteralExpr(NgqlParser.StringLiteralExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringLiteralExpr}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitStringLiteralExpr(NgqlParser.StringLiteralExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier(NgqlParser.IdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier(NgqlParser.IdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#integer}.
	 * @param ctx the parse tree
	 */
	void enterInteger(NgqlParser.IntegerContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#integer}.
	 * @param ctx the parse tree
	 */
	void exitInteger(NgqlParser.IntegerContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#stringLiteral}.
	 * @param ctx the parse tree
	 */
	void enterStringLiteral(NgqlParser.StringLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#stringLiteral}.
	 * @param ctx the parse tree
	 */
	void exitStringLiteral(NgqlParser.StringLiteralContext ctx);
}