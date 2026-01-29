// Generated from com/example/ngql/Ngql.g4 by ANTLR 4.13.1
package com.example.ngql;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class NgqlLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9,
		T__9=10, T__10=11, K_MATCH=12, K_WHERE=13, K_RETURN=14, ID=15, INT=16,
		STRING=17, WS=18;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "T__2", "T__3", "T__4", "T__5", "T__6", "T__7", "T__8",
			"T__9", "T__10", "K_MATCH", "K_WHERE", "K_RETURN", "ID", "INT", "STRING",
			"WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "','", "'('", "':'", "')'", "'.'", "'=='", "'>'", "'<'", "'>='",
			"'<='", "'!='", "'MATCH'", "'WHERE'", "'RETURN'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null,
			"K_MATCH", "K_WHERE", "K_RETURN", "ID", "INT", "STRING", "WS"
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


	public NgqlLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Ngql.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0012n\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b"+
		"\u0001\b\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0005\u000eU\b\u000e\n\u000e"+
		"\f\u000eX\t\u000e\u0001\u000f\u0004\u000f[\b\u000f\u000b\u000f\f\u000f"+
		"\\\u0001\u0010\u0001\u0010\u0005\u0010a\b\u0010\n\u0010\f\u0010d\t\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0004\u0011i\b\u0011\u000b\u0011"+
		"\f\u0011j\u0001\u0011\u0001\u0011\u0001b\u0000\u0012\u0001\u0001\u0003"+
		"\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011"+
		"\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010"+
		"!\u0011#\u0012\u0001\u0000\u0004\u0003\u0000AZ__az\u0004\u000009AZ__a"+
		"z\u0001\u000009\u0003\u0000\t\n\r\r  q\u0000\u0001\u0001\u0000\u0000\u0000"+
		"\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000"+
		"\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000"+
		"\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f"+
		"\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013"+
		"\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017"+
		"\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b"+
		"\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f"+
		"\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000"+
		"\u0000\u0000\u0001%\u0001\u0000\u0000\u0000\u0003\'\u0001\u0000\u0000"+
		"\u0000\u0005)\u0001\u0000\u0000\u0000\u0007+\u0001\u0000\u0000\u0000\t"+
		"-\u0001\u0000\u0000\u0000\u000b/\u0001\u0000\u0000\u0000\r2\u0001\u0000"+
		"\u0000\u0000\u000f4\u0001\u0000\u0000\u0000\u00116\u0001\u0000\u0000\u0000"+
		"\u00139\u0001\u0000\u0000\u0000\u0015<\u0001\u0000\u0000\u0000\u0017?"+
		"\u0001\u0000\u0000\u0000\u0019E\u0001\u0000\u0000\u0000\u001bK\u0001\u0000"+
		"\u0000\u0000\u001dR\u0001\u0000\u0000\u0000\u001fZ\u0001\u0000\u0000\u0000"+
		"!^\u0001\u0000\u0000\u0000#h\u0001\u0000\u0000\u0000%&\u0005,\u0000\u0000"+
		"&\u0002\u0001\u0000\u0000\u0000\'(\u0005(\u0000\u0000(\u0004\u0001\u0000"+
		"\u0000\u0000)*\u0005:\u0000\u0000*\u0006\u0001\u0000\u0000\u0000+,\u0005"+
		")\u0000\u0000,\b\u0001\u0000\u0000\u0000-.\u0005.\u0000\u0000.\n\u0001"+
		"\u0000\u0000\u0000/0\u0005=\u0000\u000001\u0005=\u0000\u00001\f\u0001"+
		"\u0000\u0000\u000023\u0005>\u0000\u00003\u000e\u0001\u0000\u0000\u0000"+
		"45\u0005<\u0000\u00005\u0010\u0001\u0000\u0000\u000067\u0005>\u0000\u0000"+
		"78\u0005=\u0000\u00008\u0012\u0001\u0000\u0000\u00009:\u0005<\u0000\u0000"+
		":;\u0005=\u0000\u0000;\u0014\u0001\u0000\u0000\u0000<=\u0005!\u0000\u0000"+
		"=>\u0005=\u0000\u0000>\u0016\u0001\u0000\u0000\u0000?@\u0005M\u0000\u0000"+
		"@A\u0005A\u0000\u0000AB\u0005T\u0000\u0000BC\u0005C\u0000\u0000CD\u0005"+
		"H\u0000\u0000D\u0018\u0001\u0000\u0000\u0000EF\u0005W\u0000\u0000FG\u0005"+
		"H\u0000\u0000GH\u0005E\u0000\u0000HI\u0005R\u0000\u0000IJ\u0005E\u0000"+
		"\u0000J\u001a\u0001\u0000\u0000\u0000KL\u0005R\u0000\u0000LM\u0005E\u0000"+
		"\u0000MN\u0005T\u0000\u0000NO\u0005U\u0000\u0000OP\u0005R\u0000\u0000"+
		"PQ\u0005N\u0000\u0000Q\u001c\u0001\u0000\u0000\u0000RV\u0007\u0000\u0000"+
		"\u0000SU\u0007\u0001\u0000\u0000TS\u0001\u0000\u0000\u0000UX\u0001\u0000"+
		"\u0000\u0000VT\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000\u0000W\u001e"+
		"\u0001\u0000\u0000\u0000XV\u0001\u0000\u0000\u0000Y[\u0007\u0002\u0000"+
		"\u0000ZY\u0001\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000\\Z\u0001\u0000"+
		"\u0000\u0000\\]\u0001\u0000\u0000\u0000] \u0001\u0000\u0000\u0000^b\u0005"+
		"\"\u0000\u0000_a\t\u0000\u0000\u0000`_\u0001\u0000\u0000\u0000ad\u0001"+
		"\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000b`\u0001\u0000\u0000\u0000"+
		"ce\u0001\u0000\u0000\u0000db\u0001\u0000\u0000\u0000ef\u0005\"\u0000\u0000"+
		"f\"\u0001\u0000\u0000\u0000gi\u0007\u0003\u0000\u0000hg\u0001\u0000\u0000"+
		"\u0000ij\u0001\u0000\u0000\u0000jh\u0001\u0000\u0000\u0000jk\u0001\u0000"+
		"\u0000\u0000kl\u0001\u0000\u0000\u0000lm\u0006\u0011\u0000\u0000m$\u0001"+
		"\u0000\u0000\u0000\u0005\u0000V\\bj\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}