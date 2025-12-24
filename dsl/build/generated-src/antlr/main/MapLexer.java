// Generated from MapLexer.g4 by ANTLR 4.13.1
 package edu.curtin.gamedsl.parser; 
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MapLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SIZE=1, START=2, GOAL=3, ITEM=4, OBSTACLE=5, AT=6, REQUIRES=7, MESSAGE=8, 
		PLUGIN=9, SCRIPT=10, LPAR=11, RPAR=12, LBRACE=13, RBRACE=14, COMMA=15, 
		DOT=16, BANGLBRACE=17, STRING=18, ID=19, INT=20, WS=21, SCRIPT_BODY=22;
	public static final int
		SCRIPT_MODE=1;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE", "SCRIPT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"SIZE", "START", "GOAL", "ITEM", "OBSTACLE", "AT", "REQUIRES", "MESSAGE", 
			"PLUGIN", "SCRIPT", "LPAR", "RPAR", "LBRACE", "RBRACE", "COMMA", "DOT", 
			"BANGLBRACE", "STRING", "ID", "INT", "WS", "SCRIPT_BODY", "SCRIPT_END"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'size'", "'start'", "'goal'", "'item'", "'obstacle'", "'at'", 
			"'requires'", "'message'", "'plugin'", "'script'", "'('", "')'", "'{'", 
			null, "','", "'.'", "'!{'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "SIZE", "START", "GOAL", "ITEM", "OBSTACLE", "AT", "REQUIRES", 
			"MESSAGE", "PLUGIN", "SCRIPT", "LPAR", "RPAR", "LBRACE", "RBRACE", "COMMA", 
			"DOT", "BANGLBRACE", "STRING", "ID", "INT", "WS", "SCRIPT_BODY"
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


	public MapLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "MapLexer.g4"; }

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
		"\u0004\u0000\u0016\u00a7\u0006\uffff\uffff\u0006\uffff\uffff\u0002\u0000"+
		"\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003"+
		"\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006"+
		"\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002"+
		"\n\u0007\n\u0002\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002"+
		"\u000e\u0007\u000e\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002"+
		"\u0011\u0007\u0011\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002"+
		"\u0014\u0007\u0014\u0002\u0015\u0007\u0015\u0002\u0016\u0007\u0016\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0005\u0011\u0084\b\u0011"+
		"\n\u0011\f\u0011\u0087\t\u0011\u0001\u0011\u0001\u0011\u0001\u0012\u0001"+
		"\u0012\u0005\u0012\u008d\b\u0012\n\u0012\f\u0012\u0090\t\u0012\u0001\u0013"+
		"\u0004\u0013\u0093\b\u0013\u000b\u0013\f\u0013\u0094\u0001\u0014\u0004"+
		"\u0014\u0098\b\u0014\u000b\u0014\f\u0014\u0099\u0001\u0014\u0001\u0014"+
		"\u0001\u0015\u0004\u0015\u009f\b\u0015\u000b\u0015\f\u0015\u00a0\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0000\u0000\u0017"+
		"\u0002\u0001\u0004\u0002\u0006\u0003\b\u0004\n\u0005\f\u0006\u000e\u0007"+
		"\u0010\b\u0012\t\u0014\n\u0016\u000b\u0018\f\u001a\r\u001c\u000e\u001e"+
		"\u000f \u0010\"\u0011$\u0012&\u0013(\u0014*\u0015,\u0016.\u0000\u0002"+
		"\u0000\u0001\u0006\u0003\u0000\n\n\r\r\"\"\u0003\u0000AZ__az\u0004\u0000"+
		"09AZ__az\u0001\u000009\u0003\u0000\t\n\r\r  \u0001\u0000}}\u00aa\u0000"+
		"\u0002\u0001\u0000\u0000\u0000\u0000\u0004\u0001\u0000\u0000\u0000\u0000"+
		"\u0006\u0001\u0000\u0000\u0000\u0000\b\u0001\u0000\u0000\u0000\u0000\n"+
		"\u0001\u0000\u0000\u0000\u0000\f\u0001\u0000\u0000\u0000\u0000\u000e\u0001"+
		"\u0000\u0000\u0000\u0000\u0010\u0001\u0000\u0000\u0000\u0000\u0012\u0001"+
		"\u0000\u0000\u0000\u0000\u0014\u0001\u0000\u0000\u0000\u0000\u0016\u0001"+
		"\u0000\u0000\u0000\u0000\u0018\u0001\u0000\u0000\u0000\u0000\u001a\u0001"+
		"\u0000\u0000\u0000\u0000\u001c\u0001\u0000\u0000\u0000\u0000\u001e\u0001"+
		"\u0000\u0000\u0000\u0000 \u0001\u0000\u0000\u0000\u0000\"\u0001\u0000"+
		"\u0000\u0000\u0000$\u0001\u0000\u0000\u0000\u0000&\u0001\u0000\u0000\u0000"+
		"\u0000(\u0001\u0000\u0000\u0000\u0000*\u0001\u0000\u0000\u0000\u0001,"+
		"\u0001\u0000\u0000\u0000\u0001.\u0001\u0000\u0000\u0000\u00020\u0001\u0000"+
		"\u0000\u0000\u00045\u0001\u0000\u0000\u0000\u0006;\u0001\u0000\u0000\u0000"+
		"\b@\u0001\u0000\u0000\u0000\nE\u0001\u0000\u0000\u0000\fN\u0001\u0000"+
		"\u0000\u0000\u000eQ\u0001\u0000\u0000\u0000\u0010Z\u0001\u0000\u0000\u0000"+
		"\u0012b\u0001\u0000\u0000\u0000\u0014i\u0001\u0000\u0000\u0000\u0016p"+
		"\u0001\u0000\u0000\u0000\u0018r\u0001\u0000\u0000\u0000\u001at\u0001\u0000"+
		"\u0000\u0000\u001cv\u0001\u0000\u0000\u0000\u001ex\u0001\u0000\u0000\u0000"+
		" z\u0001\u0000\u0000\u0000\"|\u0001\u0000\u0000\u0000$\u0081\u0001\u0000"+
		"\u0000\u0000&\u008a\u0001\u0000\u0000\u0000(\u0092\u0001\u0000\u0000\u0000"+
		"*\u0097\u0001\u0000\u0000\u0000,\u009e\u0001\u0000\u0000\u0000.\u00a2"+
		"\u0001\u0000\u0000\u000001\u0005s\u0000\u000012\u0005i\u0000\u000023\u0005"+
		"z\u0000\u000034\u0005e\u0000\u00004\u0003\u0001\u0000\u0000\u000056\u0005"+
		"s\u0000\u000067\u0005t\u0000\u000078\u0005a\u0000\u000089\u0005r\u0000"+
		"\u00009:\u0005t\u0000\u0000:\u0005\u0001\u0000\u0000\u0000;<\u0005g\u0000"+
		"\u0000<=\u0005o\u0000\u0000=>\u0005a\u0000\u0000>?\u0005l\u0000\u0000"+
		"?\u0007\u0001\u0000\u0000\u0000@A\u0005i\u0000\u0000AB\u0005t\u0000\u0000"+
		"BC\u0005e\u0000\u0000CD\u0005m\u0000\u0000D\t\u0001\u0000\u0000\u0000"+
		"EF\u0005o\u0000\u0000FG\u0005b\u0000\u0000GH\u0005s\u0000\u0000HI\u0005"+
		"t\u0000\u0000IJ\u0005a\u0000\u0000JK\u0005c\u0000\u0000KL\u0005l\u0000"+
		"\u0000LM\u0005e\u0000\u0000M\u000b\u0001\u0000\u0000\u0000NO\u0005a\u0000"+
		"\u0000OP\u0005t\u0000\u0000P\r\u0001\u0000\u0000\u0000QR\u0005r\u0000"+
		"\u0000RS\u0005e\u0000\u0000ST\u0005q\u0000\u0000TU\u0005u\u0000\u0000"+
		"UV\u0005i\u0000\u0000VW\u0005r\u0000\u0000WX\u0005e\u0000\u0000XY\u0005"+
		"s\u0000\u0000Y\u000f\u0001\u0000\u0000\u0000Z[\u0005m\u0000\u0000[\\\u0005"+
		"e\u0000\u0000\\]\u0005s\u0000\u0000]^\u0005s\u0000\u0000^_\u0005a\u0000"+
		"\u0000_`\u0005g\u0000\u0000`a\u0005e\u0000\u0000a\u0011\u0001\u0000\u0000"+
		"\u0000bc\u0005p\u0000\u0000cd\u0005l\u0000\u0000de\u0005u\u0000\u0000"+
		"ef\u0005g\u0000\u0000fg\u0005i\u0000\u0000gh\u0005n\u0000\u0000h\u0013"+
		"\u0001\u0000\u0000\u0000ij\u0005s\u0000\u0000jk\u0005c\u0000\u0000kl\u0005"+
		"r\u0000\u0000lm\u0005i\u0000\u0000mn\u0005p\u0000\u0000no\u0005t\u0000"+
		"\u0000o\u0015\u0001\u0000\u0000\u0000pq\u0005(\u0000\u0000q\u0017\u0001"+
		"\u0000\u0000\u0000rs\u0005)\u0000\u0000s\u0019\u0001\u0000\u0000\u0000"+
		"tu\u0005{\u0000\u0000u\u001b\u0001\u0000\u0000\u0000vw\u0005}\u0000\u0000"+
		"w\u001d\u0001\u0000\u0000\u0000xy\u0005,\u0000\u0000y\u001f\u0001\u0000"+
		"\u0000\u0000z{\u0005.\u0000\u0000{!\u0001\u0000\u0000\u0000|}\u0005!\u0000"+
		"\u0000}~\u0005{\u0000\u0000~\u007f\u0001\u0000\u0000\u0000\u007f\u0080"+
		"\u0006\u0010\u0000\u0000\u0080#\u0001\u0000\u0000\u0000\u0081\u0085\u0005"+
		"\"\u0000\u0000\u0082\u0084\b\u0000\u0000\u0000\u0083\u0082\u0001\u0000"+
		"\u0000\u0000\u0084\u0087\u0001\u0000\u0000\u0000\u0085\u0083\u0001\u0000"+
		"\u0000\u0000\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0088\u0001\u0000"+
		"\u0000\u0000\u0087\u0085\u0001\u0000\u0000\u0000\u0088\u0089\u0005\"\u0000"+
		"\u0000\u0089%\u0001\u0000\u0000\u0000\u008a\u008e\u0007\u0001\u0000\u0000"+
		"\u008b\u008d\u0007\u0002\u0000\u0000\u008c\u008b\u0001\u0000\u0000\u0000"+
		"\u008d\u0090\u0001\u0000\u0000\u0000\u008e\u008c\u0001\u0000\u0000\u0000"+
		"\u008e\u008f\u0001\u0000\u0000\u0000\u008f\'\u0001\u0000\u0000\u0000\u0090"+
		"\u008e\u0001\u0000\u0000\u0000\u0091\u0093\u0007\u0003\u0000\u0000\u0092"+
		"\u0091\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000\u0000\u0094"+
		"\u0092\u0001\u0000\u0000\u0000\u0094\u0095\u0001\u0000\u0000\u0000\u0095"+
		")\u0001\u0000\u0000\u0000\u0096\u0098\u0007\u0004\u0000\u0000\u0097\u0096"+
		"\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000\u0000\u0000\u0099\u0097"+
		"\u0001\u0000\u0000\u0000\u0099\u009a\u0001\u0000\u0000\u0000\u009a\u009b"+
		"\u0001\u0000\u0000\u0000\u009b\u009c\u0006\u0014\u0001\u0000\u009c+\u0001"+
		"\u0000\u0000\u0000\u009d\u009f\b\u0005\u0000\u0000\u009e\u009d\u0001\u0000"+
		"\u0000\u0000\u009f\u00a0\u0001\u0000\u0000\u0000\u00a0\u009e\u0001\u0000"+
		"\u0000\u0000\u00a0\u00a1\u0001\u0000\u0000\u0000\u00a1-\u0001\u0000\u0000"+
		"\u0000\u00a2\u00a3\u0005}\u0000\u0000\u00a3\u00a4\u0001\u0000\u0000\u0000"+
		"\u00a4\u00a5\u0006\u0016\u0002\u0000\u00a5\u00a6\u0006\u0016\u0003\u0000"+
		"\u00a6/\u0001\u0000\u0000\u0000\u0007\u0000\u0001\u0085\u008e\u0094\u0099"+
		"\u00a0\u0004\u0005\u0001\u0000\u0006\u0000\u0000\u0007\u000e\u0000\u0004"+
		"\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}