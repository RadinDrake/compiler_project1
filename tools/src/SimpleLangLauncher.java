import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class SimpleLangLauncher {
    private static final String JAR = "lib/antlr-complete.jar";

    private static void run(String tool, String... arguments) throws Exception {
        String suffix = File.separatorChar == (char) 92 ? ".exe" : "";
        Path binary = Path.of(System.getProperty("java.home"), "bin", tool + suffix);
        var command = new ArrayList<String>();
        command.add(binary.toString());
        command.addAll(List.of(arguments));
        int status = new ProcessBuilder(command).inheritIO().start().waitFor();
        if (status != 0) System.exit(status);
    }

    public static void main(String[] args) throws Exception {
        String mode = args[0];
        String file = null;
        if (!mode.equals("all")) {
            if (args.length > 1) {
                file = args[1];
            } else {
                JFileChooser picker = new JFileChooser(Path.of("samples").toAbsolutePath().toFile());
                picker.setFileFilter(new FileNameExtensionFilter("SimpleLang (*.sl)", "sl"));
                if (picker.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return;
                file = picker.getSelectedFile().getPath();
            }
            if (!file.endsWith(".sl") || !Files.isRegularFile(Path.of(file))) {
                System.err.println("Select a .sl file before running this configuration.");
                System.exit(2);
            }
        }
        Files.createDirectories(Path.of("gen"));
        Files.createDirectories(Path.of("bin"));
        run("java", "-jar", JAR, "-Dlanguage=Java", "-no-listener", "-no-visitor",
                "-Xexact-output-dir", "-o", "gen", "src/grammar/SimpleLang.g4");
        run("javac", "--release", "17", "-encoding", "UTF-8", "-cp", JAR, "-d", "bin",
                "gen/SimpleLangLexer.java", "gen/SimpleLangParser.java",
                "src/Main.java", "src/RunSamples.java");
        String classPath = "bin" + File.pathSeparator + JAR;
        switch (mode) {
            case "all" -> run("java", "-cp", classPath, "RunSamples", "samples");
            case "parse" -> run("java", "-cp", classPath, "Main", file);
            case "tree" -> run("java", "-cp", classPath, "org.antlr.v4.gui.TestRig",
                    "SimpleLang", "program", "-encoding", "UTF-8", "-tree", "-gui", file);
            default -> throw new IllegalArgumentException(mode);
        }
    }
}
