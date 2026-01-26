// Generated from com/example/ngql/Ngql.g4 by ANTLR 4.13.1
package com.example.ngql;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link NgqlParser}.
 */
public interface NgqlListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link NgqlParser#query}.
	 * @param ctx the parse tree
	 */
	void enterQuery(NgqlParser.QueryContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#query}.
	 * @param ctx the parse tree
	 */
	void exitQuery(NgqlParser.QueryContext ctx);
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
	 * Enter a parse tree produced by {@link NgqlParser#match_statement}.
	 * @param ctx the parse tree
	 */
	void enterMatch_statement(NgqlParser.Match_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#match_statement}.
	 * @param ctx the parse tree
	 */
	void exitMatch_statement(NgqlParser.Match_statementContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#go_statement}.
	 * @param ctx the parse tree
	 */
	void enterGo_statement(NgqlParser.Go_statementContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#go_statement}.
	 * @param ctx the parse tree
	 */
	void exitGo_statement(NgqlParser.Go_statementContext ctx);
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
	 * Enter a parse tree produced by {@link NgqlParser#path_pattern}.
	 * @param ctx the parse tree
	 */
	void enterPath_pattern(NgqlParser.Path_patternContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#path_pattern}.
	 * @param ctx the parse tree
	 */
	void exitPath_pattern(NgqlParser.Path_patternContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#vertex_pattern}.
	 * @param ctx the parse tree
	 */
	void enterVertex_pattern(NgqlParser.Vertex_patternContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#vertex_pattern}.
	 * @param ctx the parse tree
	 */
	void exitVertex_pattern(NgqlParser.Vertex_patternContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForwardEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 */
	void enterForwardEdge(NgqlParser.ForwardEdgeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForwardEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 */
	void exitForwardEdge(NgqlParser.ForwardEdgeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BackwardEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 */
	void enterBackwardEdge(NgqlParser.BackwardEdgeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BackwardEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 */
	void exitBackwardEdge(NgqlParser.BackwardEdgeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UndirectedEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 */
	void enterUndirectedEdge(NgqlParser.UndirectedEdgeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UndirectedEdge}
	 * labeled alternative in {@link NgqlParser#edge_pattern}.
	 * @param ctx the parse tree
	 */
	void exitUndirectedEdge(NgqlParser.UndirectedEdgeContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#step_clause}.
	 * @param ctx the parse tree
	 */
	void enterStep_clause(NgqlParser.Step_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#step_clause}.
	 * @param ctx the parse tree
	 */
	void exitStep_clause(NgqlParser.Step_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#from_clause}.
	 * @param ctx the parse tree
	 */
	void enterFrom_clause(NgqlParser.From_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#from_clause}.
	 * @param ctx the parse tree
	 */
	void exitFrom_clause(NgqlParser.From_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#vertex_id_list}.
	 * @param ctx the parse tree
	 */
	void enterVertex_id_list(NgqlParser.Vertex_id_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#vertex_id_list}.
	 * @param ctx the parse tree
	 */
	void exitVertex_id_list(NgqlParser.Vertex_id_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#over_clause}.
	 * @param ctx the parse tree
	 */
	void enterOver_clause(NgqlParser.Over_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#over_clause}.
	 * @param ctx the parse tree
	 */
	void exitOver_clause(NgqlParser.Over_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#edge_type_list}.
	 * @param ctx the parse tree
	 */
	void enterEdge_type_list(NgqlParser.Edge_type_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#edge_type_list}.
	 * @param ctx the parse tree
	 */
	void exitEdge_type_list(NgqlParser.Edge_type_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#where_clause}.
	 * @param ctx the parse tree
	 */
	void enterWhere_clause(NgqlParser.Where_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#where_clause}.
	 * @param ctx the parse tree
	 */
	void exitWhere_clause(NgqlParser.Where_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#return_clause}.
	 * @param ctx the parse tree
	 */
	void enterReturn_clause(NgqlParser.Return_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#return_clause}.
	 * @param ctx the parse tree
	 */
	void exitReturn_clause(NgqlParser.Return_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#yield_clause}.
	 * @param ctx the parse tree
	 */
	void enterYield_clause(NgqlParser.Yield_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#yield_clause}.
	 * @param ctx the parse tree
	 */
	void exitYield_clause(NgqlParser.Yield_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link NgqlParser#result_column}.
	 * @param ctx the parse tree
	 */
	void enterResult_column(NgqlParser.Result_columnContext ctx);
	/**
	 * Exit a parse tree produced by {@link NgqlParser#result_column}.
	 * @param ctx the parse tree
	 */
	void exitResult_column(NgqlParser.Result_columnContext ctx);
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
	 * Enter a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(NgqlParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(NgqlParser.ParenExprContext ctx);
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
	 * Enter a parse tree produced by the {@code IdentifierAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierAtom(NgqlParser.IdentifierAtomContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierAtom(NgqlParser.IdentifierAtomContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyAccessAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterPropertyAccessAtom(NgqlParser.PropertyAccessAtomContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyAccessAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitPropertyAccessAtom(NgqlParser.PropertyAccessAtomContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterStringAtom(NgqlParser.StringAtomContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitStringAtom(NgqlParser.StringAtomContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IntegerAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterIntegerAtom(NgqlParser.IntegerAtomContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IntegerAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitIntegerAtom(NgqlParser.IntegerAtomContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BooleanAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterBooleanAtom(NgqlParser.BooleanAtomContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BooleanAtom}
	 * labeled alternative in {@link NgqlParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitBooleanAtom(NgqlParser.BooleanAtomContext ctx);
}