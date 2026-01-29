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
	 * Enter a parse tree produced by the {@code stringLiteral}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterStringLiteral(NgqlParser.StringLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringLiteral}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitStringLiteral(NgqlParser.StringLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code variable}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterVariable(NgqlParser.VariableContext ctx);
	/**
	 * Exit a parse tree produced by the {@code variable}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitVariable(NgqlParser.VariableContext ctx);
	/**
	 * Enter a parse tree produced by the {@code propertyAccess}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPropertyAccess(NgqlParser.PropertyAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code propertyAccess}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPropertyAccess(NgqlParser.PropertyAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code integerLiteral}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterIntegerLiteral(NgqlParser.IntegerLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code integerLiteral}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitIntegerLiteral(NgqlParser.IntegerLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code comparisonExpression}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterComparisonExpression(NgqlParser.ComparisonExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code comparisonExpression}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitComparisonExpression(NgqlParser.ComparisonExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterParenExpression(NgqlParser.ParenExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpression}
	 * labeled alternative in {@link NgqlParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitParenExpression(NgqlParser.ParenExpressionContext ctx);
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