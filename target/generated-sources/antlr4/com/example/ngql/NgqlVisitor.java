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
	 * Visit a parse tree produced by {@link NgqlParser#query}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQuery(NgqlParser.QueryContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(NgqlParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#match_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMatch_statement(NgqlParser.Match_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#go_statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGo_statement(NgqlParser.Go_statementContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPattern(NgqlParser.PatternContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#path_pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPath_pattern(NgqlParser.Path_patternContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#vertex_pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVertex_pattern(NgqlParser.Vertex_patternContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForwardEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForwardEdge(NgqlParser.ForwardEdgeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BackwardEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBackwardEdge(NgqlParser.BackwardEdgeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UndirectedEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUndirectedEdge(NgqlParser.UndirectedEdgeContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#step_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStep_clause(NgqlParser.Step_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#from_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFrom_clause(NgqlParser.From_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#vertex_id_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVertex_id_list(NgqlParser.Vertex_id_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#over_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOver_clause(NgqlParser.Over_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#edge_type_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEdge_type_list(NgqlParser.Edge_type_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#where_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhere_clause(NgqlParser.Where_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#return_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturn_clause(NgqlParser.Return_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#yield_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYield_clause(NgqlParser.Yield_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link NgqlParser#result_column}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitResult_column(NgqlParser.Result_columnContext ctx);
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
	 * Visit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(NgqlParser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OrExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(NgqlParser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierAtom(NgqlParser.IdentifierAtomContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyAccessAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyAccessAtom(NgqlParser.PropertyAccessAtomContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringAtom(NgqlParser.StringAtomContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IntegerAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntegerAtom(NgqlParser.IntegerAtomContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BooleanAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanAtom(NgqlParser.BooleanAtomContext ctx);
}