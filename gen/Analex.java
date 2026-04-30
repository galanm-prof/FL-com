// Generated from C:/FJGM/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/LF/src/Analex.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Analex extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		BLANK=1, TAB=2, EOL=3, PROGRAM=4, VARIABLES=5, INSTRUCTIONS=6, EVAL=7, 
		DEF=8, NUMBER=9, IDENT=10, OPENPARENTHESIS=11, CLOSEDPARENTHESIS=12, SEMICOLON=13, 
		COMMA=14, PLUS=15, MINUS=16, TIMES=17, COM_B=18, COM_L=19;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"BLANK", "TAB", "EOL", "DIGIT", "LETTER", "PROGRAM", "VARIABLES", "INSTRUCTIONS", 
			"EVAL", "DEF", "NUMBER", "IDENT", "OPENPARENTHESIS", "CLOSEDPARENTHESIS", 
			"SEMICOLON", "COMMA", "PLUS", "MINUS", "TIMES", "COM_B", "COM_L"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "' '", "'\\t'", null, "'PROGRAM'", "'VARIABLES'", "'INSTRUCTIONS'", 
			"'EVAL'", "'DEF'", null, null, "'('", "')'", "';'", "','", "'+'", "'-'", 
			"'*'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BLANK", "TAB", "EOL", "PROGRAM", "VARIABLES", "INSTRUCTIONS", 
			"EVAL", "DEF", "NUMBER", "IDENT", "OPENPARENTHESIS", "CLOSEDPARENTHESIS", 
			"SEMICOLON", "COMMA", "PLUS", "MINUS", "TIMES", "COM_B", "COM_L"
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


	public Analex(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Analex.g4"; }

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
		"\u0004\u0000\u0013\u009f\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0003\u00025\b\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\n\u0003\nh\b\n\u0001\n\u0004\nk\b\n\u000b"+
		"\n\f\nl\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000br\b\u000b\n\u000b"+
		"\f\u000bu\t\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0005\u0013\u0089\b\u0013\n\u0013\f\u0013\u008c\t\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0005\u0014\u0097\b\u0014\n\u0014\f\u0014\u009a\t\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0002\u008a\u0098\u0000"+
		"\u0015\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0000\t\u0000\u000b\u0004"+
		"\r\u0005\u000f\u0006\u0011\u0007\u0013\b\u0015\t\u0017\n\u0019\u000b\u001b"+
		"\f\u001d\r\u001f\u000e!\u000f#\u0010%\u0011\'\u0012)\u0013\u0001\u0000"+
		"\u0002\u0001\u000009\u0002\u0000AZaz\u00a3\u0000\u0001\u0001\u0000\u0000"+
		"\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000"+
		"\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000"+
		"\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000"+
		"\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000"+
		"\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000"+
		"\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000"+
		"\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000"+
		"#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000\'\u0001"+
		"\u0000\u0000\u0000\u0000)\u0001\u0000\u0000\u0000\u0001+\u0001\u0000\u0000"+
		"\u0000\u0003/\u0001\u0000\u0000\u0000\u00054\u0001\u0000\u0000\u0000\u0007"+
		":\u0001\u0000\u0000\u0000\t<\u0001\u0000\u0000\u0000\u000b>\u0001\u0000"+
		"\u0000\u0000\rF\u0001\u0000\u0000\u0000\u000fP\u0001\u0000\u0000\u0000"+
		"\u0011]\u0001\u0000\u0000\u0000\u0013b\u0001\u0000\u0000\u0000\u0015g"+
		"\u0001\u0000\u0000\u0000\u0017n\u0001\u0000\u0000\u0000\u0019v\u0001\u0000"+
		"\u0000\u0000\u001bx\u0001\u0000\u0000\u0000\u001dz\u0001\u0000\u0000\u0000"+
		"\u001f|\u0001\u0000\u0000\u0000!~\u0001\u0000\u0000\u0000#\u0080\u0001"+
		"\u0000\u0000\u0000%\u0082\u0001\u0000\u0000\u0000\'\u0084\u0001\u0000"+
		"\u0000\u0000)\u0092\u0001\u0000\u0000\u0000+,\u0005 \u0000\u0000,-\u0001"+
		"\u0000\u0000\u0000-.\u0006\u0000\u0000\u0000.\u0002\u0001\u0000\u0000"+
		"\u0000/0\u0005\t\u0000\u000001\u0001\u0000\u0000\u000012\u0006\u0001\u0000"+
		"\u00002\u0004\u0001\u0000\u0000\u000035\u0005\r\u0000\u000043\u0001\u0000"+
		"\u0000\u000045\u0001\u0000\u0000\u000056\u0001\u0000\u0000\u000067\u0005"+
		"\n\u0000\u000078\u0001\u0000\u0000\u000089\u0006\u0002\u0000\u00009\u0006"+
		"\u0001\u0000\u0000\u0000:;\u0007\u0000\u0000\u0000;\b\u0001\u0000\u0000"+
		"\u0000<=\u0007\u0001\u0000\u0000=\n\u0001\u0000\u0000\u0000>?\u0005P\u0000"+
		"\u0000?@\u0005R\u0000\u0000@A\u0005O\u0000\u0000AB\u0005G\u0000\u0000"+
		"BC\u0005R\u0000\u0000CD\u0005A\u0000\u0000DE\u0005M\u0000\u0000E\f\u0001"+
		"\u0000\u0000\u0000FG\u0005V\u0000\u0000GH\u0005A\u0000\u0000HI\u0005R"+
		"\u0000\u0000IJ\u0005I\u0000\u0000JK\u0005A\u0000\u0000KL\u0005B\u0000"+
		"\u0000LM\u0005L\u0000\u0000MN\u0005E\u0000\u0000NO\u0005S\u0000\u0000"+
		"O\u000e\u0001\u0000\u0000\u0000PQ\u0005I\u0000\u0000QR\u0005N\u0000\u0000"+
		"RS\u0005S\u0000\u0000ST\u0005T\u0000\u0000TU\u0005R\u0000\u0000UV\u0005"+
		"U\u0000\u0000VW\u0005C\u0000\u0000WX\u0005T\u0000\u0000XY\u0005I\u0000"+
		"\u0000YZ\u0005O\u0000\u0000Z[\u0005N\u0000\u0000[\\\u0005S\u0000\u0000"+
		"\\\u0010\u0001\u0000\u0000\u0000]^\u0005E\u0000\u0000^_\u0005V\u0000\u0000"+
		"_`\u0005A\u0000\u0000`a\u0005L\u0000\u0000a\u0012\u0001\u0000\u0000\u0000"+
		"bc\u0005D\u0000\u0000cd\u0005E\u0000\u0000de\u0005F\u0000\u0000e\u0014"+
		"\u0001\u0000\u0000\u0000fh\u0005-\u0000\u0000gf\u0001\u0000\u0000\u0000"+
		"gh\u0001\u0000\u0000\u0000hj\u0001\u0000\u0000\u0000ik\u0003\u0007\u0003"+
		"\u0000ji\u0001\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000lj\u0001\u0000"+
		"\u0000\u0000lm\u0001\u0000\u0000\u0000m\u0016\u0001\u0000\u0000\u0000"+
		"ns\u0003\t\u0004\u0000or\u0003\t\u0004\u0000pr\u0003\u0007\u0003\u0000"+
		"qo\u0001\u0000\u0000\u0000qp\u0001\u0000\u0000\u0000ru\u0001\u0000\u0000"+
		"\u0000sq\u0001\u0000\u0000\u0000st\u0001\u0000\u0000\u0000t\u0018\u0001"+
		"\u0000\u0000\u0000us\u0001\u0000\u0000\u0000vw\u0005(\u0000\u0000w\u001a"+
		"\u0001\u0000\u0000\u0000xy\u0005)\u0000\u0000y\u001c\u0001\u0000\u0000"+
		"\u0000z{\u0005;\u0000\u0000{\u001e\u0001\u0000\u0000\u0000|}\u0005,\u0000"+
		"\u0000} \u0001\u0000\u0000\u0000~\u007f\u0005+\u0000\u0000\u007f\"\u0001"+
		"\u0000\u0000\u0000\u0080\u0081\u0005-\u0000\u0000\u0081$\u0001\u0000\u0000"+
		"\u0000\u0082\u0083\u0005*\u0000\u0000\u0083&\u0001\u0000\u0000\u0000\u0084"+
		"\u0085\u0005/\u0000\u0000\u0085\u0086\u0005*\u0000\u0000\u0086\u008a\u0001"+
		"\u0000\u0000\u0000\u0087\u0089\t\u0000\u0000\u0000\u0088\u0087\u0001\u0000"+
		"\u0000\u0000\u0089\u008c\u0001\u0000\u0000\u0000\u008a\u008b\u0001\u0000"+
		"\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u008b\u008d\u0001\u0000"+
		"\u0000\u0000\u008c\u008a\u0001\u0000\u0000\u0000\u008d\u008e\u0005*\u0000"+
		"\u0000\u008e\u008f\u0005/\u0000\u0000\u008f\u0090\u0001\u0000\u0000\u0000"+
		"\u0090\u0091\u0006\u0013\u0000\u0000\u0091(\u0001\u0000\u0000\u0000\u0092"+
		"\u0093\u0005/\u0000\u0000\u0093\u0094\u0005/\u0000\u0000\u0094\u0098\u0001"+
		"\u0000\u0000\u0000\u0095\u0097\t\u0000\u0000\u0000\u0096\u0095\u0001\u0000"+
		"\u0000\u0000\u0097\u009a\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000"+
		"\u0000\u0000\u0098\u0096\u0001\u0000\u0000\u0000\u0099\u009b\u0001\u0000"+
		"\u0000\u0000\u009a\u0098\u0001\u0000\u0000\u0000\u009b\u009c\u0003\u0005"+
		"\u0002\u0000\u009c\u009d\u0001\u0000\u0000\u0000\u009d\u009e\u0006\u0014"+
		"\u0000\u0000\u009e*\u0001\u0000\u0000\u0000\b\u00004glqs\u008a\u0098\u0001"+
		"\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}