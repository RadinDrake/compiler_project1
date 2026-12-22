// Generated from Syudent-intliJ/src/grammar/SimpleLang.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class SimpleLangLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		MAIN=1, IF=2, ELSE=3, INT=4, BOOL=5, STRING=6, TRUE=7, FALSE=8, PRINT=9, 
		LBRACE=10, RBRACE=11, SEMI=12, ASSIGN=13, PLUS=14, MINUS=15, MULT=16, 
		DIV=17, LPAR=18, RPAR=19, ID=20, STRING_VAL=21, INT_VAL=22, WHITE_SPACE=23, 
		LINE_COMMENT=24, BLOCK_COMMENT=25;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"MAIN", "IF", "ELSE", "INT", "BOOL", "STRING", "TRUE", "FALSE", "PRINT", 
			"LBRACE", "RBRACE", "SEMI", "ASSIGN", "PLUS", "MINUS", "MULT", "DIV", 
			"LPAR", "RPAR", "ID", "STRING_VAL", "INT_VAL", "WHITE_SPACE", "LINE_COMMENT", 
			"BLOCK_COMMENT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'main'", "'if'", "'else'", "'int'", "'bool'", "'string'", "'true'", 
			"'false'", "'print'", "'{'", "'}'", "';'", "'='", "'+'", "'-'", "'*'", 
			"'/'", "'('", "')'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "MAIN", "IF", "ELSE", "INT", "BOOL", "STRING", "TRUE", "FALSE", 
			"PRINT", "LBRACE", "RBRACE", "SEMI", "ASSIGN", "PLUS", "MINUS", "MULT", 
			"DIV", "LPAR", "RPAR", "ID", "STRING_VAL", "INT_VAL", "WHITE_SPACE", 
			"LINE_COMMENT", "BLOCK_COMMENT"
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


	public SimpleLangLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "SimpleLang.g4"; }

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
		"\u0004\u0000\u0019\u00b1\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014"+
		"\u0002\u0015\u0007\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017"+
		"\u0002\u0018\u0007\u0018\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001"+
		"\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0005"+
		"\u0013x\b\u0013\n\u0013\f\u0013{\t\u0013\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0005\u0014\u0081\b\u0014\n\u0014\f\u0014\u0084\t\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0005\u0015"+
		"\u008b\b\u0015\n\u0015\f\u0015\u008e\t\u0015\u0003\u0015\u0090\b\u0015"+
		"\u0001\u0016\u0004\u0016\u0093\b\u0016\u000b\u0016\f\u0016\u0094\u0001"+
		"\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0005"+
		"\u0017\u009d\b\u0017\n\u0017\f\u0017\u00a0\t\u0017\u0001\u0017\u0001\u0017"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0005\u0018\u00a8\b\u0018"+
		"\n\u0018\f\u0018\u00ab\t\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u00a9\u0000\u0019\u0001\u0001\u0003\u0002\u0005"+
		"\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013\n"+
		"\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010!\u0011"+
		"#\u0012%\u0013\'\u0014)\u0015+\u0016-\u0017/\u00181\u0019\u0001\u0000"+
		"\b\u0003\u0000AZ__az\u0004\u000009AZ__az\u0005\u0000\"\"\\\\nnrrtt\u0004"+
		"\u0000\n\n\r\r\"\"\\\\\u0001\u000019\u0001\u000009\u0003\u0000\t\n\r\r"+
		"  \u0002\u0000\n\n\r\r\u00b8\u0000\u0001\u0001\u0000\u0000\u0000\u0000"+
		"\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000"+
		"\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b"+
		"\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001"+
		"\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001"+
		"\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001"+
		"\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001"+
		"\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001"+
		"\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000\u0000"+
		"\u0000\u0000%\u0001\u0000\u0000\u0000\u0000\'\u0001\u0000\u0000\u0000"+
		"\u0000)\u0001\u0000\u0000\u0000\u0000+\u0001\u0000\u0000\u0000\u0000-"+
		"\u0001\u0000\u0000\u0000\u0000/\u0001\u0000\u0000\u0000\u00001\u0001\u0000"+
		"\u0000\u0000\u00013\u0001\u0000\u0000\u0000\u00038\u0001\u0000\u0000\u0000"+
		"\u0005;\u0001\u0000\u0000\u0000\u0007@\u0001\u0000\u0000\u0000\tD\u0001"+
		"\u0000\u0000\u0000\u000bI\u0001\u0000\u0000\u0000\rP\u0001\u0000\u0000"+
		"\u0000\u000fU\u0001\u0000\u0000\u0000\u0011[\u0001\u0000\u0000\u0000\u0013"+
		"a\u0001\u0000\u0000\u0000\u0015c\u0001\u0000\u0000\u0000\u0017e\u0001"+
		"\u0000\u0000\u0000\u0019g\u0001\u0000\u0000\u0000\u001bi\u0001\u0000\u0000"+
		"\u0000\u001dk\u0001\u0000\u0000\u0000\u001fm\u0001\u0000\u0000\u0000!"+
		"o\u0001\u0000\u0000\u0000#q\u0001\u0000\u0000\u0000%s\u0001\u0000\u0000"+
		"\u0000\'u\u0001\u0000\u0000\u0000)|\u0001\u0000\u0000\u0000+\u008f\u0001"+
		"\u0000\u0000\u0000-\u0092\u0001\u0000\u0000\u0000/\u0098\u0001\u0000\u0000"+
		"\u00001\u00a3\u0001\u0000\u0000\u000034\u0005m\u0000\u000045\u0005a\u0000"+
		"\u000056\u0005i\u0000\u000067\u0005n\u0000\u00007\u0002\u0001\u0000\u0000"+
		"\u000089\u0005i\u0000\u00009:\u0005f\u0000\u0000:\u0004\u0001\u0000\u0000"+
		"\u0000;<\u0005e\u0000\u0000<=\u0005l\u0000\u0000=>\u0005s\u0000\u0000"+
		">?\u0005e\u0000\u0000?\u0006\u0001\u0000\u0000\u0000@A\u0005i\u0000\u0000"+
		"AB\u0005n\u0000\u0000BC\u0005t\u0000\u0000C\b\u0001\u0000\u0000\u0000"+
		"DE\u0005b\u0000\u0000EF\u0005o\u0000\u0000FG\u0005o\u0000\u0000GH\u0005"+
		"l\u0000\u0000H\n\u0001\u0000\u0000\u0000IJ\u0005s\u0000\u0000JK\u0005"+
		"t\u0000\u0000KL\u0005r\u0000\u0000LM\u0005i\u0000\u0000MN\u0005n\u0000"+
		"\u0000NO\u0005g\u0000\u0000O\f\u0001\u0000\u0000\u0000PQ\u0005t\u0000"+
		"\u0000QR\u0005r\u0000\u0000RS\u0005u\u0000\u0000ST\u0005e\u0000\u0000"+
		"T\u000e\u0001\u0000\u0000\u0000UV\u0005f\u0000\u0000VW\u0005a\u0000\u0000"+
		"WX\u0005l\u0000\u0000XY\u0005s\u0000\u0000YZ\u0005e\u0000\u0000Z\u0010"+
		"\u0001\u0000\u0000\u0000[\\\u0005p\u0000\u0000\\]\u0005r\u0000\u0000]"+
		"^\u0005i\u0000\u0000^_\u0005n\u0000\u0000_`\u0005t\u0000\u0000`\u0012"+
		"\u0001\u0000\u0000\u0000ab\u0005{\u0000\u0000b\u0014\u0001\u0000\u0000"+
		"\u0000cd\u0005}\u0000\u0000d\u0016\u0001\u0000\u0000\u0000ef\u0005;\u0000"+
		"\u0000f\u0018\u0001\u0000\u0000\u0000gh\u0005=\u0000\u0000h\u001a\u0001"+
		"\u0000\u0000\u0000ij\u0005+\u0000\u0000j\u001c\u0001\u0000\u0000\u0000"+
		"kl\u0005-\u0000\u0000l\u001e\u0001\u0000\u0000\u0000mn\u0005*\u0000\u0000"+
		"n \u0001\u0000\u0000\u0000op\u0005/\u0000\u0000p\"\u0001\u0000\u0000\u0000"+
		"qr\u0005(\u0000\u0000r$\u0001\u0000\u0000\u0000st\u0005)\u0000\u0000t"+
		"&\u0001\u0000\u0000\u0000uy\u0007\u0000\u0000\u0000vx\u0007\u0001\u0000"+
		"\u0000wv\u0001\u0000\u0000\u0000x{\u0001\u0000\u0000\u0000yw\u0001\u0000"+
		"\u0000\u0000yz\u0001\u0000\u0000\u0000z(\u0001\u0000\u0000\u0000{y\u0001"+
		"\u0000\u0000\u0000|\u0082\u0005\"\u0000\u0000}~\u0005\\\u0000\u0000~\u0081"+
		"\u0007\u0002\u0000\u0000\u007f\u0081\b\u0003\u0000\u0000\u0080}\u0001"+
		"\u0000\u0000\u0000\u0080\u007f\u0001\u0000\u0000\u0000\u0081\u0084\u0001"+
		"\u0000\u0000\u0000\u0082\u0080\u0001\u0000\u0000\u0000\u0082\u0083\u0001"+
		"\u0000\u0000\u0000\u0083\u0085\u0001\u0000\u0000\u0000\u0084\u0082\u0001"+
		"\u0000\u0000\u0000\u0085\u0086\u0005\"\u0000\u0000\u0086*\u0001\u0000"+
		"\u0000\u0000\u0087\u0090\u00050\u0000\u0000\u0088\u008c\u0007\u0004\u0000"+
		"\u0000\u0089\u008b\u0007\u0005\u0000\u0000\u008a\u0089\u0001\u0000\u0000"+
		"\u0000\u008b\u008e\u0001\u0000\u0000\u0000\u008c\u008a\u0001\u0000\u0000"+
		"\u0000\u008c\u008d\u0001\u0000\u0000\u0000\u008d\u0090\u0001\u0000\u0000"+
		"\u0000\u008e\u008c\u0001\u0000\u0000\u0000\u008f\u0087\u0001\u0000\u0000"+
		"\u0000\u008f\u0088\u0001\u0000\u0000\u0000\u0090,\u0001\u0000\u0000\u0000"+
		"\u0091\u0093\u0007\u0006\u0000\u0000\u0092\u0091\u0001\u0000\u0000\u0000"+
		"\u0093\u0094\u0001\u0000\u0000\u0000\u0094\u0092\u0001\u0000\u0000\u0000"+
		"\u0094\u0095\u0001\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000\u0000"+
		"\u0096\u0097\u0006\u0016\u0000\u0000\u0097.\u0001\u0000\u0000\u0000\u0098"+
		"\u0099\u0005/\u0000\u0000\u0099\u009a\u0005/\u0000\u0000\u009a\u009e\u0001"+
		"\u0000\u0000\u0000\u009b\u009d\b\u0007\u0000\u0000\u009c\u009b\u0001\u0000"+
		"\u0000\u0000\u009d\u00a0\u0001\u0000\u0000\u0000\u009e\u009c\u0001\u0000"+
		"\u0000\u0000\u009e\u009f\u0001\u0000\u0000\u0000\u009f\u00a1\u0001\u0000"+
		"\u0000\u0000\u00a0\u009e\u0001\u0000\u0000\u0000\u00a1\u00a2\u0006\u0017"+
		"\u0000\u0000\u00a20\u0001\u0000\u0000\u0000\u00a3\u00a4\u0005/\u0000\u0000"+
		"\u00a4\u00a5\u0005*\u0000\u0000\u00a5\u00a9\u0001\u0000\u0000\u0000\u00a6"+
		"\u00a8\t\u0000\u0000\u0000\u00a7\u00a6\u0001\u0000\u0000\u0000\u00a8\u00ab"+
		"\u0001\u0000\u0000\u0000\u00a9\u00aa\u0001\u0000\u0000\u0000\u00a9\u00a7"+
		"\u0001\u0000\u0000\u0000\u00aa\u00ac\u0001\u0000\u0000\u0000\u00ab\u00a9"+
		"\u0001\u0000\u0000\u0000\u00ac\u00ad\u0005*\u0000\u0000\u00ad\u00ae\u0005"+
		"/\u0000\u0000\u00ae\u00af\u0001\u0000\u0000\u0000\u00af\u00b0\u0006\u0018"+
		"\u0000\u0000\u00b02\u0001\u0000\u0000\u0000\t\u0000y\u0080\u0082\u008c"+
		"\u008f\u0094\u009e\u00a9\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}