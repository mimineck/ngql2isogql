// Generated from com/example/ngql/Ngql.g4 by ANTLR 4.13.1
package com.example.ngql;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class NgqlParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9,
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17,
		T__17=18, K_MATCH=19, K_RETURN=20, K_WHERE=21, K_GO=22, K_FROM=23, K_OVER=24,
		K_STEPS=25, K_REVERSELY=26, K_YIELD=27, K_AS=28, K_AND=29, K_OR=30, K_XOR=31,
		K_TRUE=32, K_FALSE=33, ID=34, STRING=35, INTEGER=36, BOOLEAN=37, WS=38;
	public static final int
		RULE_query = 0, RULE_statement = 1, RULE_match_statement = 2, RULE_go_statement = 3,
		RULE_pattern = 4, RULE_path_pattern = 5, RULE_vertex_pattern = 6, RULE_edge_pattern = 7,
		RULE_step_clause = 8, RULE_from_clause = 9, RULE_vertex_id_list = 10,
		RULE_over_clause = 11, RULE_edge_type_list = 12, RULE_where_clause = 13,
		RULE_return_clause = 14, RULE_yield_clause = 15, RULE_result_column = 16,
		RULE_expression = 17, RULE_atom = 18;
	private static String[] makeRuleNames() {
		return new String[] {
			"query", "statement", "match_statement", "go_statement", "pattern", "path_pattern",
			"vertex_pattern", "edge_pattern", "step_clause", "from_clause", "vertex_id_list",
			"over_clause", "edge_type_list", "where_clause", "return_clause", "yield_clause",
			"result_column", "expression", "atom"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "','", "'('", "':'", "')'", "'-'", "'['", "']'", "'>'", "'<'",
			"'*'", "'/'", "'%'", "'+'", "'=='", "'!='", "'>='", "'<='", "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null,
			null, null, null, null, null, null, null, "K_MATCH", "K_RETURN", "K_WHERE",
			"K_GO", "K_FROM", "K_OVER", "K_STEPS", "K_REVERSELY", "K_YIELD", "K_AS",
			"K_AND", "K_OR", "K_XOR", "K_TRUE", "K_FALSE", "ID", "STRING", "INTEGER",
			"BOOLEAN", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Ngql.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public NgqlParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class QueryContext extends ParserRuleContext {
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode EOF() { return getToken(NgqlParser.EOF, 0); }
		public QueryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_query; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterQuery(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitQuery(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitQuery(this);
			else return visitor.visitChildren(this);
		}
	}

	public final QueryContext query() throws RecognitionException {
		QueryContext _localctx = new QueryContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_query);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(38);
			statement();
			setState(39);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public Match_statementContext match_statement() {
			return getRuleContext(Match_statementContext.class,0);
		}
		public Go_statementContext go_statement() {
			return getRuleContext(Go_statementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(43);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case K_MATCH:
				enterOuterAlt(_localctx, 1);
				{
				setState(41);
				match_statement();
				}
				break;
			case K_GO:
				enterOuterAlt(_localctx, 2);
				{
				setState(42);
				go_statement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Match_statementContext extends ParserRuleContext {
		public TerminalNode K_MATCH() { return getToken(NgqlParser.K_MATCH, 0); }
		public PatternContext pattern() {
			return getRuleContext(PatternContext.class,0);
		}
		public Return_clauseContext return_clause() {
			return getRuleContext(Return_clauseContext.class,0);
		}
		public Where_clauseContext where_clause() {
			return getRuleContext(Where_clauseContext.class,0);
		}
		public Match_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_match_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterMatch_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitMatch_statement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitMatch_statement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Match_statementContext match_statement() throws RecognitionException {
		Match_statementContext _localctx = new Match_statementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_match_statement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(45);
			match(K_MATCH);
			setState(46);
			pattern();
			setState(48);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==K_WHERE) {
				{
				setState(47);
				where_clause();
				}
			}

			setState(50);
			return_clause();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Go_statementContext extends ParserRuleContext {
		public TerminalNode K_GO() { return getToken(NgqlParser.K_GO, 0); }
		public From_clauseContext from_clause() {
			return getRuleContext(From_clauseContext.class,0);
		}
		public Over_clauseContext over_clause() {
			return getRuleContext(Over_clauseContext.class,0);
		}
		public Step_clauseContext step_clause() {
			return getRuleContext(Step_clauseContext.class,0);
		}
		public Where_clauseContext where_clause() {
			return getRuleContext(Where_clauseContext.class,0);
		}
		public Yield_clauseContext yield_clause() {
			return getRuleContext(Yield_clauseContext.class,0);
		}
		public Go_statementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_go_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterGo_statement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitGo_statement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitGo_statement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Go_statementContext go_statement() throws RecognitionException {
		Go_statementContext _localctx = new Go_statementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_go_statement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(52);
			match(K_GO);
			setState(54);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INTEGER) {
				{
				setState(53);
				step_clause();
				}
			}

			setState(56);
			from_clause();
			setState(57);
			over_clause();
			setState(59);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==K_WHERE) {
				{
				setState(58);
				where_clause();
				}
			}

			setState(62);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==K_YIELD) {
				{
				setState(61);
				yield_clause();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PatternContext extends ParserRuleContext {
		public List<Path_patternContext> path_pattern() {
			return getRuleContexts(Path_patternContext.class);
		}
		public Path_patternContext path_pattern(int i) {
			return getRuleContext(Path_patternContext.class,i);
		}
		public PatternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pattern; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterPattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitPattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitPattern(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PatternContext pattern() throws RecognitionException {
		PatternContext _localctx = new PatternContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_pattern);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(64);
			path_pattern();
			setState(69);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__0) {
				{
				{
				setState(65);
				match(T__0);
				setState(66);
				path_pattern();
				}
				}
				setState(71);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Path_patternContext extends ParserRuleContext {
		public List<Vertex_patternContext> vertex_pattern() {
			return getRuleContexts(Vertex_patternContext.class);
		}
		public Vertex_patternContext vertex_pattern(int i) {
			return getRuleContext(Vertex_patternContext.class,i);
		}
		public List<Edge_patternContext> edge_pattern() {
			return getRuleContexts(Edge_patternContext.class);
		}
		public Edge_patternContext edge_pattern(int i) {
			return getRuleContext(Edge_patternContext.class,i);
		}
		public Path_patternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_path_pattern; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterPath_pattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitPath_pattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitPath_pattern(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Path_patternContext path_pattern() throws RecognitionException {
		Path_patternContext _localctx = new Path_patternContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_path_pattern);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(72);
			vertex_pattern();
			setState(78);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__4 || _la==T__8) {
				{
				{
				setState(73);
				edge_pattern();
				setState(74);
				vertex_pattern();
				}
				}
				setState(80);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Vertex_patternContext extends ParserRuleContext {
		public Token variable;
		public Token label;
		public List<TerminalNode> ID() { return getTokens(NgqlParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(NgqlParser.ID, i);
		}
		public Vertex_patternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vertex_pattern; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterVertex_pattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitVertex_pattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitVertex_pattern(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Vertex_patternContext vertex_pattern() throws RecognitionException {
		Vertex_patternContext _localctx = new Vertex_patternContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_vertex_pattern);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			match(T__1);
			setState(83);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(82);
				((Vertex_patternContext)_localctx).variable = match(ID);
				}
			}

			setState(87);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__2) {
				{
				setState(85);
				match(T__2);
				setState(86);
				((Vertex_patternContext)_localctx).label = match(ID);
				}
			}

			setState(89);
			match(T__3);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Edge_patternContext extends ParserRuleContext {
		public Edge_patternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_edge_pattern; }

		public Edge_patternContext() { }
		public void copyFrom(Edge_patternContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UndirectedEdgeContext extends Edge_patternContext {
		public Token variable;
		public Token label;
		public List<TerminalNode> ID() { return getTokens(NgqlParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(NgqlParser.ID, i);
		}
		public UndirectedEdgeContext(Edge_patternContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterUndirectedEdge(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitUndirectedEdge(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitUndirectedEdge(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BackwardEdgeContext extends Edge_patternContext {
		public Token variable;
		public Token label;
		public List<TerminalNode> ID() { return getTokens(NgqlParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(NgqlParser.ID, i);
		}
		public BackwardEdgeContext(Edge_patternContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterBackwardEdge(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitBackwardEdge(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitBackwardEdge(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForwardEdgeContext extends Edge_patternContext {
		public Token variable;
		public Token label;
		public List<TerminalNode> ID() { return getTokens(NgqlParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(NgqlParser.ID, i);
		}
		public ForwardEdgeContext(Edge_patternContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterForwardEdge(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitForwardEdge(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitForwardEdge(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Edge_patternContext edge_pattern() throws RecognitionException {
		Edge_patternContext _localctx = new Edge_patternContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_edge_pattern);
		int _la;
		try {
			setState(126);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				_localctx = new ForwardEdgeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(91);
				match(T__4);
				setState(92);
				match(T__5);
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(93);
					((ForwardEdgeContext)_localctx).variable = match(ID);
					}
				}

				setState(98);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__2) {
					{
					setState(96);
					match(T__2);
					setState(97);
					((ForwardEdgeContext)_localctx).label = match(ID);
					}
				}

				setState(100);
				match(T__6);
				setState(101);
				match(T__4);
				setState(102);
				match(T__7);
				}
				break;
			case 2:
				_localctx = new BackwardEdgeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(103);
				match(T__8);
				setState(104);
				match(T__4);
				setState(105);
				match(T__5);
				setState(107);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(106);
					((BackwardEdgeContext)_localctx).variable = match(ID);
					}
				}

				setState(111);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__2) {
					{
					setState(109);
					match(T__2);
					setState(110);
					((BackwardEdgeContext)_localctx).label = match(ID);
					}
				}

				setState(113);
				match(T__6);
				setState(114);
				match(T__4);
				}
				break;
			case 3:
				_localctx = new UndirectedEdgeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(115);
				match(T__4);
				setState(116);
				match(T__5);
				setState(118);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ID) {
					{
					setState(117);
					((UndirectedEdgeContext)_localctx).variable = match(ID);
					}
				}

				setState(122);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__2) {
					{
					setState(120);
					match(T__2);
					setState(121);
					((UndirectedEdgeContext)_localctx).label = match(ID);
					}
				}

				setState(124);
				match(T__6);
				setState(125);
				match(T__4);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Step_clauseContext extends ParserRuleContext {
		public TerminalNode INTEGER() { return getToken(NgqlParser.INTEGER, 0); }
		public TerminalNode K_STEPS() { return getToken(NgqlParser.K_STEPS, 0); }
		public Step_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_step_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterStep_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitStep_clause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitStep_clause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Step_clauseContext step_clause() throws RecognitionException {
		Step_clauseContext _localctx = new Step_clauseContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_step_clause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(128);
			match(INTEGER);
			setState(129);
			match(K_STEPS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class From_clauseContext extends ParserRuleContext {
		public Token variable;
		public TerminalNode K_FROM() { return getToken(NgqlParser.K_FROM, 0); }
		public Vertex_id_listContext vertex_id_list() {
			return getRuleContext(Vertex_id_listContext.class,0);
		}
		public TerminalNode ID() { return getToken(NgqlParser.ID, 0); }
		public From_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_from_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterFrom_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitFrom_clause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitFrom_clause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final From_clauseContext from_clause() throws RecognitionException {
		From_clauseContext _localctx = new From_clauseContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_from_clause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(131);
			match(K_FROM);
			setState(134);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				{
				setState(132);
				vertex_id_list();
				}
				break;
			case ID:
				{
				setState(133);
				((From_clauseContext)_localctx).variable = match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Vertex_id_listContext extends ParserRuleContext {
		public List<TerminalNode> STRING() { return getTokens(NgqlParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(NgqlParser.STRING, i);
		}
		public Vertex_id_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vertex_id_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterVertex_id_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitVertex_id_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitVertex_id_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Vertex_id_listContext vertex_id_list() throws RecognitionException {
		Vertex_id_listContext _localctx = new Vertex_id_listContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_vertex_id_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(136);
			match(STRING);
			setState(141);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__0) {
				{
				{
				setState(137);
				match(T__0);
				setState(138);
				match(STRING);
				}
				}
				setState(143);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Over_clauseContext extends ParserRuleContext {
		public TerminalNode K_OVER() { return getToken(NgqlParser.K_OVER, 0); }
		public Edge_type_listContext edge_type_list() {
			return getRuleContext(Edge_type_listContext.class,0);
		}
		public TerminalNode K_REVERSELY() { return getToken(NgqlParser.K_REVERSELY, 0); }
		public Over_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_over_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterOver_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitOver_clause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitOver_clause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Over_clauseContext over_clause() throws RecognitionException {
		Over_clauseContext _localctx = new Over_clauseContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_over_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			match(K_OVER);
			setState(145);
			edge_type_list();
			setState(147);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==K_REVERSELY) {
				{
				setState(146);
				match(K_REVERSELY);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Edge_type_listContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(NgqlParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(NgqlParser.ID, i);
		}
		public Edge_type_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_edge_type_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterEdge_type_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitEdge_type_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitEdge_type_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Edge_type_listContext edge_type_list() throws RecognitionException {
		Edge_type_listContext _localctx = new Edge_type_listContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_edge_type_list);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(149);
			match(ID);
			setState(154);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__0) {
				{
				{
				setState(150);
				match(T__0);
				setState(151);
				match(ID);
				}
				}
				setState(156);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Where_clauseContext extends ParserRuleContext {
		public TerminalNode K_WHERE() { return getToken(NgqlParser.K_WHERE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public Where_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_where_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterWhere_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitWhere_clause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitWhere_clause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Where_clauseContext where_clause() throws RecognitionException {
		Where_clauseContext _localctx = new Where_clauseContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_where_clause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(157);
			match(K_WHERE);
			setState(158);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Return_clauseContext extends ParserRuleContext {
		public TerminalNode K_RETURN() { return getToken(NgqlParser.K_RETURN, 0); }
		public List<Result_columnContext> result_column() {
			return getRuleContexts(Result_columnContext.class);
		}
		public Result_columnContext result_column(int i) {
			return getRuleContext(Result_columnContext.class,i);
		}
		public Return_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_return_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterReturn_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitReturn_clause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitReturn_clause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Return_clauseContext return_clause() throws RecognitionException {
		Return_clauseContext _localctx = new Return_clauseContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_return_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			match(K_RETURN);
			setState(161);
			result_column();
			setState(166);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__0) {
				{
				{
				setState(162);
				match(T__0);
				setState(163);
				result_column();
				}
				}
				setState(168);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Yield_clauseContext extends ParserRuleContext {
		public TerminalNode K_YIELD() { return getToken(NgqlParser.K_YIELD, 0); }
		public List<Result_columnContext> result_column() {
			return getRuleContexts(Result_columnContext.class);
		}
		public Result_columnContext result_column(int i) {
			return getRuleContext(Result_columnContext.class,i);
		}
		public Yield_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_yield_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterYield_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitYield_clause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitYield_clause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Yield_clauseContext yield_clause() throws RecognitionException {
		Yield_clauseContext _localctx = new Yield_clauseContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_yield_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			match(K_YIELD);
			setState(170);
			result_column();
			setState(175);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__0) {
				{
				{
				setState(171);
				match(T__0);
				setState(172);
				result_column();
				}
				}
				setState(177);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Result_columnContext extends ParserRuleContext {
		public Token alias;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode K_AS() { return getToken(NgqlParser.K_AS, 0); }
		public TerminalNode ID() { return getToken(NgqlParser.ID, 0); }
		public Result_columnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_result_column; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterResult_column(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitResult_column(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitResult_column(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Result_columnContext result_column() throws RecognitionException {
		Result_columnContext _localctx = new Result_columnContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_result_column);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(178);
			expression(0);
			setState(181);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==K_AS) {
				{
				setState(179);
				match(K_AS);
				setState(180);
				((Result_columnContext)_localctx).alias = match(ID);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }

		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AndExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode K_AND() { return getToken(NgqlParser.K_AND, 0); }
		public AndExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterAndExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitAndExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitAndExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MultiplicativeExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public MultiplicativeExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterMultiplicativeExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitMultiplicativeExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitMultiplicativeExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AdditiveExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public AdditiveExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterAdditiveExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitAdditiveExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitAdditiveExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RelationalExprContext extends ExpressionContext {
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public RelationalExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterRelationalExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitRelationalExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitRelationalExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AtomExprContext extends ExpressionContext {
		public AtomContext atom() {
			return getRuleContext(AtomContext.class,0);
		}
		public AtomExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterAtomExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitAtomExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitAtomExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParenExprContext extends ExpressionContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ParenExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterParenExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitParenExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitParenExpr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OrExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode K_OR() { return getToken(NgqlParser.K_OR, 0); }
		public OrExprContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterOrExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitOrExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitOrExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 34;
		enterRecursionRule(_localctx, 34, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(189);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
			case STRING:
			case INTEGER:
			case BOOLEAN:
				{
				_localctx = new AtomExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(184);
				atom();
				}
				break;
			case T__1:
				{
				_localctx = new ParenExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(185);
				match(T__1);
				setState(186);
				expression(0);
				setState(187);
				match(T__3);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(208);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(206);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
					case 1:
						{
						_localctx = new MultiplicativeExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(191);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(192);
						((MultiplicativeExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 7168L) != 0)) ) {
							((MultiplicativeExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(193);
						expression(7);
						}
						break;
					case 2:
						{
						_localctx = new AdditiveExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(194);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(195);
						((AdditiveExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__4 || _la==T__12) ) {
							((AdditiveExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(196);
						expression(6);
						}
						break;
					case 3:
						{
						_localctx = new RelationalExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(197);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(198);
						((RelationalExprContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 246528L) != 0)) ) {
							((RelationalExprContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(199);
						expression(5);
						}
						break;
					case 4:
						{
						_localctx = new AndExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(200);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(201);
						match(K_AND);
						setState(202);
						expression(4);
						}
						break;
					case 5:
						{
						_localctx = new OrExprContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(203);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(204);
						match(K_OR);
						setState(205);
						expression(3);
						}
						break;
					}
					}
				}
				setState(210);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AtomContext extends ParserRuleContext {
		public AtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atom; }

		public AtomContext() { }
		public void copyFrom(AtomContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IntegerAtomContext extends AtomContext {
		public TerminalNode INTEGER() { return getToken(NgqlParser.INTEGER, 0); }
		public IntegerAtomContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterIntegerAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitIntegerAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitIntegerAtom(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringAtomContext extends AtomContext {
		public TerminalNode STRING() { return getToken(NgqlParser.STRING, 0); }
		public StringAtomContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterStringAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitStringAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitStringAtom(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PropertyAccessAtomContext extends AtomContext {
		public List<TerminalNode> ID() { return getTokens(NgqlParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(NgqlParser.ID, i);
		}
		public PropertyAccessAtomContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterPropertyAccessAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitPropertyAccessAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitPropertyAccessAtom(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BooleanAtomContext extends AtomContext {
		public TerminalNode BOOLEAN() { return getToken(NgqlParser.BOOLEAN, 0); }
		public BooleanAtomContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterBooleanAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitBooleanAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitBooleanAtom(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierAtomContext extends AtomContext {
		public TerminalNode ID() { return getToken(NgqlParser.ID, 0); }
		public IdentifierAtomContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).enterIdentifierAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof NgqlListener ) ((NgqlListener)listener).exitIdentifierAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof NgqlVisitor ) return ((NgqlVisitor<? extends T>)visitor).visitIdentifierAtom(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AtomContext atom() throws RecognitionException {
		AtomContext _localctx = new AtomContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_atom);
		try {
			setState(218);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,26,_ctx) ) {
			case 1:
				_localctx = new IdentifierAtomContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(211);
				match(ID);
				}
				break;
			case 2:
				_localctx = new PropertyAccessAtomContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(212);
				match(ID);
				setState(213);
				match(T__17);
				setState(214);
				match(ID);
				}
				break;
			case 3:
				_localctx = new StringAtomContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(215);
				match(STRING);
				}
				break;
			case 4:
				_localctx = new IntegerAtomContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(216);
				match(INTEGER);
				}
				break;
			case 5:
				_localctx = new BooleanAtomContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(217);
				match(BOOLEAN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 17:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 6);
		case 1:
			return precpred(_ctx, 5);
		case 2:
			return precpred(_ctx, 4);
		case 3:
			return precpred(_ctx, 3);
		case 4:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001&\u00dd\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0003\u0001"+
		",\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u00021\b\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0003\u00037\b\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0003\u0003<\b\u0003\u0001\u0003\u0003"+
		"\u0003?\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004D\b\u0004"+
		"\n\u0004\f\u0004G\t\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0005\u0005M\b\u0005\n\u0005\f\u0005P\t\u0005\u0001\u0006\u0001\u0006"+
		"\u0003\u0006T\b\u0006\u0001\u0006\u0001\u0006\u0003\u0006X\b\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007_\b"+
		"\u0007\u0001\u0007\u0001\u0007\u0003\u0007c\b\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003"+
		"\u0007l\b\u0007\u0001\u0007\u0001\u0007\u0003\u0007p\b\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007w\b\u0007"+
		"\u0001\u0007\u0001\u0007\u0003\u0007{\b\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u007f\b\u0007\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0003\t\u0087\b\t\u0001\n\u0001\n\u0001\n\u0005\n\u008c\b\n\n\n\f\n"+
		"\u008f\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u0094\b\u000b"+
		"\u0001\f\u0001\f\u0001\f\u0005\f\u0099\b\f\n\f\f\f\u009c\t\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0005\u000e"+
		"\u00a5\b\u000e\n\u000e\f\u000e\u00a8\t\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0005\u000f\u00ae\b\u000f\n\u000f\f\u000f\u00b1\t\u000f"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u00b6\b\u0010\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011"+
		"\u00be\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u00cf\b\u0011"+
		"\n\u0011\f\u0011\u00d2\t\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012\u00db\b\u0012\u0001"+
		"\u0012\u0000\u0001\"\u0013\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012"+
		"\u0014\u0016\u0018\u001a\u001c\u001e \"$\u0000\u0003\u0001\u0000\n\f\u0002"+
		"\u0000\u0005\u0005\r\r\u0002\u0000\b\t\u000e\u0011\u00eb\u0000&\u0001"+
		"\u0000\u0000\u0000\u0002+\u0001\u0000\u0000\u0000\u0004-\u0001\u0000\u0000"+
		"\u0000\u00064\u0001\u0000\u0000\u0000\b@\u0001\u0000\u0000\u0000\nH\u0001"+
		"\u0000\u0000\u0000\fQ\u0001\u0000\u0000\u0000\u000e~\u0001\u0000\u0000"+
		"\u0000\u0010\u0080\u0001\u0000\u0000\u0000\u0012\u0083\u0001\u0000\u0000"+
		"\u0000\u0014\u0088\u0001\u0000\u0000\u0000\u0016\u0090\u0001\u0000\u0000"+
		"\u0000\u0018\u0095\u0001\u0000\u0000\u0000\u001a\u009d\u0001\u0000\u0000"+
		"\u0000\u001c\u00a0\u0001\u0000\u0000\u0000\u001e\u00a9\u0001\u0000\u0000"+
		"\u0000 \u00b2\u0001\u0000\u0000\u0000\"\u00bd\u0001\u0000\u0000\u0000"+
		"$\u00da\u0001\u0000\u0000\u0000&\'\u0003\u0002\u0001\u0000\'(\u0005\u0000"+
		"\u0000\u0001(\u0001\u0001\u0000\u0000\u0000),\u0003\u0004\u0002\u0000"+
		"*,\u0003\u0006\u0003\u0000+)\u0001\u0000\u0000\u0000+*\u0001\u0000\u0000"+
		"\u0000,\u0003\u0001\u0000\u0000\u0000-.\u0005\u0013\u0000\u0000.0\u0003"+
		"\b\u0004\u0000/1\u0003\u001a\r\u00000/\u0001\u0000\u0000\u000001\u0001"+
		"\u0000\u0000\u000012\u0001\u0000\u0000\u000023\u0003\u001c\u000e\u0000"+
		"3\u0005\u0001\u0000\u0000\u000046\u0005\u0016\u0000\u000057\u0003\u0010"+
		"\b\u000065\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u000078\u0001\u0000"+
		"\u0000\u000089\u0003\u0012\t\u00009;\u0003\u0016\u000b\u0000:<\u0003\u001a"+
		"\r\u0000;:\u0001\u0000\u0000\u0000;<\u0001\u0000\u0000\u0000<>\u0001\u0000"+
		"\u0000\u0000=?\u0003\u001e\u000f\u0000>=\u0001\u0000\u0000\u0000>?\u0001"+
		"\u0000\u0000\u0000?\u0007\u0001\u0000\u0000\u0000@E\u0003\n\u0005\u0000"+
		"AB\u0005\u0001\u0000\u0000BD\u0003\n\u0005\u0000CA\u0001\u0000\u0000\u0000"+
		"DG\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000\u0000EF\u0001\u0000\u0000"+
		"\u0000F\t\u0001\u0000\u0000\u0000GE\u0001\u0000\u0000\u0000HN\u0003\f"+
		"\u0006\u0000IJ\u0003\u000e\u0007\u0000JK\u0003\f\u0006\u0000KM\u0001\u0000"+
		"\u0000\u0000LI\u0001\u0000\u0000\u0000MP\u0001\u0000\u0000\u0000NL\u0001"+
		"\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000O\u000b\u0001\u0000\u0000"+
		"\u0000PN\u0001\u0000\u0000\u0000QS\u0005\u0002\u0000\u0000RT\u0005\"\u0000"+
		"\u0000SR\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000TW\u0001\u0000"+
		"\u0000\u0000UV\u0005\u0003\u0000\u0000VX\u0005\"\u0000\u0000WU\u0001\u0000"+
		"\u0000\u0000WX\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000\u0000YZ\u0005"+
		"\u0004\u0000\u0000Z\r\u0001\u0000\u0000\u0000[\\\u0005\u0005\u0000\u0000"+
		"\\^\u0005\u0006\u0000\u0000]_\u0005\"\u0000\u0000^]\u0001\u0000\u0000"+
		"\u0000^_\u0001\u0000\u0000\u0000_b\u0001\u0000\u0000\u0000`a\u0005\u0003"+
		"\u0000\u0000ac\u0005\"\u0000\u0000b`\u0001\u0000\u0000\u0000bc\u0001\u0000"+
		"\u0000\u0000cd\u0001\u0000\u0000\u0000de\u0005\u0007\u0000\u0000ef\u0005"+
		"\u0005\u0000\u0000f\u007f\u0005\b\u0000\u0000gh\u0005\t\u0000\u0000hi"+
		"\u0005\u0005\u0000\u0000ik\u0005\u0006\u0000\u0000jl\u0005\"\u0000\u0000"+
		"kj\u0001\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000lo\u0001\u0000\u0000"+
		"\u0000mn\u0005\u0003\u0000\u0000np\u0005\"\u0000\u0000om\u0001\u0000\u0000"+
		"\u0000op\u0001\u0000\u0000\u0000pq\u0001\u0000\u0000\u0000qr\u0005\u0007"+
		"\u0000\u0000r\u007f\u0005\u0005\u0000\u0000st\u0005\u0005\u0000\u0000"+
		"tv\u0005\u0006\u0000\u0000uw\u0005\"\u0000\u0000vu\u0001\u0000\u0000\u0000"+
		"vw\u0001\u0000\u0000\u0000wz\u0001\u0000\u0000\u0000xy\u0005\u0003\u0000"+
		"\u0000y{\u0005\"\u0000\u0000zx\u0001\u0000\u0000\u0000z{\u0001\u0000\u0000"+
		"\u0000{|\u0001\u0000\u0000\u0000|}\u0005\u0007\u0000\u0000}\u007f\u0005"+
		"\u0005\u0000\u0000~[\u0001\u0000\u0000\u0000~g\u0001\u0000\u0000\u0000"+
		"~s\u0001\u0000\u0000\u0000\u007f\u000f\u0001\u0000\u0000\u0000\u0080\u0081"+
		"\u0005$\u0000\u0000\u0081\u0082\u0005\u0019\u0000\u0000\u0082\u0011\u0001"+
		"\u0000\u0000\u0000\u0083\u0086\u0005\u0017\u0000\u0000\u0084\u0087\u0003"+
		"\u0014\n\u0000\u0085\u0087\u0005\"\u0000\u0000\u0086\u0084\u0001\u0000"+
		"\u0000\u0000\u0086\u0085\u0001\u0000\u0000\u0000\u0087\u0013\u0001\u0000"+
		"\u0000\u0000\u0088\u008d\u0005#\u0000\u0000\u0089\u008a\u0005\u0001\u0000"+
		"\u0000\u008a\u008c\u0005#\u0000\u0000\u008b\u0089\u0001\u0000\u0000\u0000"+
		"\u008c\u008f\u0001\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000"+
		"\u008d\u008e\u0001\u0000\u0000\u0000\u008e\u0015\u0001\u0000\u0000\u0000"+
		"\u008f\u008d\u0001\u0000\u0000\u0000\u0090\u0091\u0005\u0018\u0000\u0000"+
		"\u0091\u0093\u0003\u0018\f\u0000\u0092\u0094\u0005\u001a\u0000\u0000\u0093"+
		"\u0092\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000\u0000\u0094"+
		"\u0017\u0001\u0000\u0000\u0000\u0095\u009a\u0005\"\u0000\u0000\u0096\u0097"+
		"\u0005\u0001\u0000\u0000\u0097\u0099\u0005\"\u0000\u0000\u0098\u0096\u0001"+
		"\u0000\u0000\u0000\u0099\u009c\u0001\u0000\u0000\u0000\u009a\u0098\u0001"+
		"\u0000\u0000\u0000\u009a\u009b\u0001\u0000\u0000\u0000\u009b\u0019\u0001"+
		"\u0000\u0000\u0000\u009c\u009a\u0001\u0000\u0000\u0000\u009d\u009e\u0005"+
		"\u0015\u0000\u0000\u009e\u009f\u0003\"\u0011\u0000\u009f\u001b\u0001\u0000"+
		"\u0000\u0000\u00a0\u00a1\u0005\u0014\u0000\u0000\u00a1\u00a6\u0003 \u0010"+
		"\u0000\u00a2\u00a3\u0005\u0001\u0000\u0000\u00a3\u00a5\u0003 \u0010\u0000"+
		"\u00a4\u00a2\u0001\u0000\u0000\u0000\u00a5\u00a8\u0001\u0000\u0000\u0000"+
		"\u00a6\u00a4\u0001\u0000\u0000\u0000\u00a6\u00a7\u0001\u0000\u0000\u0000"+
		"\u00a7\u001d\u0001\u0000\u0000\u0000\u00a8\u00a6\u0001\u0000\u0000\u0000"+
		"\u00a9\u00aa\u0005\u001b\u0000\u0000\u00aa\u00af\u0003 \u0010\u0000\u00ab"+
		"\u00ac\u0005\u0001\u0000\u0000\u00ac\u00ae\u0003 \u0010\u0000\u00ad\u00ab"+
		"\u0001\u0000\u0000\u0000\u00ae\u00b1\u0001\u0000\u0000\u0000\u00af\u00ad"+
		"\u0001\u0000\u0000\u0000\u00af\u00b0\u0001\u0000\u0000\u0000\u00b0\u001f"+
		"\u0001\u0000\u0000\u0000\u00b1\u00af\u0001\u0000\u0000\u0000\u00b2\u00b5"+
		"\u0003\"\u0011\u0000\u00b3\u00b4\u0005\u001c\u0000\u0000\u00b4\u00b6\u0005"+
		"\"\u0000\u0000\u00b5\u00b3\u0001\u0000\u0000\u0000\u00b5\u00b6\u0001\u0000"+
		"\u0000\u0000\u00b6!\u0001\u0000\u0000\u0000\u00b7\u00b8\u0006\u0011\uffff"+
		"\uffff\u0000\u00b8\u00be\u0003$\u0012\u0000\u00b9\u00ba\u0005\u0002\u0000"+
		"\u0000\u00ba\u00bb\u0003\"\u0011\u0000\u00bb\u00bc\u0005\u0004\u0000\u0000"+
		"\u00bc\u00be\u0001\u0000\u0000\u0000\u00bd\u00b7\u0001\u0000\u0000\u0000"+
		"\u00bd\u00b9\u0001\u0000\u0000\u0000\u00be\u00d0\u0001\u0000\u0000\u0000"+
		"\u00bf\u00c0\n\u0006\u0000\u0000\u00c0\u00c1\u0007\u0000\u0000\u0000\u00c1"+
		"\u00cf\u0003\"\u0011\u0007\u00c2\u00c3\n\u0005\u0000\u0000\u00c3\u00c4"+
		"\u0007\u0001\u0000\u0000\u00c4\u00cf\u0003\"\u0011\u0006\u00c5\u00c6\n"+
		"\u0004\u0000\u0000\u00c6\u00c7\u0007\u0002\u0000\u0000\u00c7\u00cf\u0003"+
		"\"\u0011\u0005\u00c8\u00c9\n\u0003\u0000\u0000\u00c9\u00ca\u0005\u001d"+
		"\u0000\u0000\u00ca\u00cf\u0003\"\u0011\u0004\u00cb\u00cc\n\u0002\u0000"+
		"\u0000\u00cc\u00cd\u0005\u001e\u0000\u0000\u00cd\u00cf\u0003\"\u0011\u0003"+
		"\u00ce\u00bf\u0001\u0000\u0000\u0000\u00ce\u00c2\u0001\u0000\u0000\u0000"+
		"\u00ce\u00c5\u0001\u0000\u0000\u0000\u00ce\u00c8\u0001\u0000\u0000\u0000"+
		"\u00ce\u00cb\u0001\u0000\u0000\u0000\u00cf\u00d2\u0001\u0000\u0000\u0000"+
		"\u00d0\u00ce\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001\u0000\u0000\u0000"+
		"\u00d1#\u0001\u0000\u0000\u0000\u00d2\u00d0\u0001\u0000\u0000\u0000\u00d3"+
		"\u00db\u0005\"\u0000\u0000\u00d4\u00d5\u0005\"\u0000\u0000\u00d5\u00d6"+
		"\u0005\u0012\u0000\u0000\u00d6\u00db\u0005\"\u0000\u0000\u00d7\u00db\u0005"+
		"#\u0000\u0000\u00d8\u00db\u0005$\u0000\u0000\u00d9\u00db\u0005%\u0000"+
		"\u0000\u00da\u00d3\u0001\u0000\u0000\u0000\u00da\u00d4\u0001\u0000\u0000"+
		"\u0000\u00da\u00d7\u0001\u0000\u0000\u0000\u00da\u00d8\u0001\u0000\u0000"+
		"\u0000\u00da\u00d9\u0001\u0000\u0000\u0000\u00db%\u0001\u0000\u0000\u0000"+
		"\u001b+06;>ENSW^bkovz~\u0086\u008d\u0093\u009a\u00a6\u00af\u00b5\u00bd"+
		"\u00ce\u00d0\u00da";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}