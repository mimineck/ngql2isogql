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
	 * Visit a parse tree produced by {@link NgqlParser#nodePattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNodePattern(NgqlParser.NodePatternContext ctx);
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
	 * Visit a parse tree produced by {@link NgqlParser#expressionList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionList(NgqlParser.ExpressionListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Multiplicative}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicative(NgqlParser.MultiplicativeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Additive}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditive(NgqlParser.AdditiveContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Or}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOr(NgqlParser.OrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code And}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnd(NgqlParser.AndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelational(NgqlParser.RelationalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AtomExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtomExpr(NgqlParser.AtomExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(NgqlParser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Variable}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariable(NgqlParser.VariableContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropAccess}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropAccess(NgqlParser.PropAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IntegerLiteral}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntegerLiteral(NgqlParser.IntegerLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringLiteralExpr}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteralExpr(NgqlParser.StringLiteralExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifier(NgqlParser.IdentifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#integer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInteger(NgqlParser.IntegerContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#stringLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteral(NgqlParser.StringLiteralContext ctx);
}