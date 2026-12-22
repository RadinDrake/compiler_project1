import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import java.io.IOException;

/** Syntax checker for one SimpleLang source file. Does not execute it. */
public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: java Main <file.sl>");
            System.exit(2);
        }
        int[] errors = {0};
        BaseErrorListener listener = new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object symbol,
                                    int line, int column, String message,
                                    RecognitionException exception) {
                errors[0]++;
                System.err.println(args[0] + ":" + line + ":" + column + " " + message);
            }
        };
        SimpleLangLexer lexer = new SimpleLangLexer(CharStreams.fromFileName(args[0]));
        SimpleLangParser parser = new SimpleLangParser(new CommonTokenStream(lexer));
        lexer.removeErrorListeners();
        lexer.addErrorListener(listener);
        parser.removeErrorListeners();
        parser.addErrorListener(listener);
        parser.program();
        if (errors[0] == 0) {
            System.out.println("Parsed successfully.");
        } else {
            System.out.println("Parsing failed with " + errors[0] + " syntax error(s).");
            System.exit(1);
        }
    }
}
