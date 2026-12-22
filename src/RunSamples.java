import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Parse each SimpleLang sample and report its result. */
public class RunSamples {
    private static String colored(String message, boolean success) {
        if (System.getenv("NO_COLOR") != null) return message;
        return (success ? "\u001b[32m" : "\u001b[31m") + message + "\u001b[0m";
    }

    private static List<Path> sources(Path directory) throws IOException {
        try (Stream<Path> paths = Files.list(directory)) {
            return paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".sl"))
                    .sorted().collect(Collectors.toList());
        }
    }

    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            System.err.println("Usage: java RunSamples [samples-folder]");
            System.exit(2);
        }
        Path directory = Path.of(args.length == 1 ? args[0] : "samples");
        List<Path> files = sources(directory);
        if (files.isEmpty()) {
            System.err.println("No valid .sl samples found in " + directory);
            System.exit(2);
        }
        int passed = 0;
        for (Path file : files) {
            List<String> errors = new ArrayList<>();
            BaseErrorListener listener = new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object symbol,
                                        int line, int column, String message,
                                        RecognitionException exception) {
                    errors.add(line + ":" + column + " " + message);
                }
            };
            SimpleLangLexer lexer = new SimpleLangLexer(CharStreams.fromPath(file));
            SimpleLangParser parser = new SimpleLangParser(new CommonTokenStream(lexer));
            lexer.removeErrorListeners();
            lexer.addErrorListener(listener);
            parser.removeErrorListeners();
            parser.addErrorListener(listener);
            parser.program();
            String name = file.getFileName().toString();
            if (errors.isEmpty()) {
                passed++;
                System.out.println(colored("PASS", true) + "  " + name);
            } else {
                System.out.println(colored("FAIL", false) + "  " + name + "  " + errors.get(0));
            }
        }
        System.out.println(colored(passed + "/" + files.size() + " samples passed.", passed == files.size()));
        if (passed != files.size()) System.exit(1);
    }
}
