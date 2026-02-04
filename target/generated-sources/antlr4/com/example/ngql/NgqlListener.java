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
	 * Enter a parse tree produced by {@link NgqlParser#pathPattern}.
	 * @param ctx the parse tree
	 */
	void enterPathPattern(NgqlParser.PathPatternContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#pathPattern}.
	 * @param ctx the parse tree
	 */
	void exitPathPattern(NgqlParser.PathPatternContext ctx);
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
	 * Enter a parse tree produced by {@link NgqlParser#edgePattern}.
	 * @param ctx the parse tree
	 */
	void enterEdgePattern(NgqlParser.EdgePatternContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#edgePattern}.
	 * @param ctx the parse tree
	 */
	void exitEdgePattern(NgqlParser.EdgePatternContext ctx);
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
	 * Enter a parse tree produced by the {@code AndExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAndExpr(NgqlParser.AndExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AndExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAndExpr(NgqlParser.AndExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MultiplicativeExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicativeExpr(NgqlParser.MultiplicativeExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MultiplicativeExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicativeExpr(NgqlParser.MultiplicativeExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AdditiveExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveExpr(NgqlParser.AdditiveExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AdditiveExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveExpr(NgqlParser.AdditiveExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenthesizedExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterParenthesizedExpr(NgqlParser.ParenthesizedExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenthesizedExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitParenthesizedExpr(NgqlParser.ParenthesizedExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RelationalExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalExpr(NgqlParser.RelationalExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RelationalExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalExpr(NgqlParser.RelationalExprContext ctx);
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
	 * Enter a parse tree produced by the {@code OrExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(NgqlParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OrExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(NgqlParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterAtom(NgqlParser.AtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitAtom(NgqlParser.AtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#propAccess}.
	 * @param ctx the parse tree
	 */
	void enterPropAccess(NgqlParser.PropAccessContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#propAccess}.
	 * @param ctx the parse tree
	 */
	void exitPropAccess(NgqlParser.PropAccessContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#variable}.
	 * @param ctx the parse tree
	 */
	void enterVariable(NgqlParser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#variable}.
	 * @param ctx the parse tree
	 */
	void exitVariable(NgqlParser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(NgqlParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(NgqlParser.LiteralContext ctx);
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
}