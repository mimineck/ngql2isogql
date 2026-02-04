// Generated from com/example/ngql/Ngql.g4 by ANTLR 4.13.1
package com.example.ngql;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link NgqlParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface NgqlVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link NgqlParser#ngql}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgql(NgqlParser.NgqlContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(NgqlParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#matchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMatchClause(NgqlParser.MatchClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPattern(NgqlParser.PatternContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#pathPattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPathPattern(NgqlParser.PathPatternContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#nodePattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNodePattern(NgqlParser.NodePatternContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#edgePattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEdgePattern(NgqlParser.EdgePatternContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#whereClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhereClause(NgqlParser.WhereClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#returnClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnClause(NgqlParser.ReturnClauseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AndExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpr(NgqlParser.AndExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MultiplicativeExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeExpr(NgqlParser.MultiplicativeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AdditiveExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveExpr(NgqlParser.AdditiveExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenthesizedExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenthesizedExpr(NgqlParser.ParenthesizedExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RelationalExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpr(NgqlParser.RelationalExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AtomExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtomExpr(NgqlParser.AtomExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OrExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(NgqlParser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom(NgqlParser.AtomContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#propAccess}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropAccess(NgqlParser.PropAccessContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#variable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(NgqlParser.VariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(NgqlParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifier(NgqlParser.IdentifierContext ctx);
}