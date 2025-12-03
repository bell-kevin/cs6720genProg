package routines.genprog;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Executes a Maven test command and extracts the number of failing tests.
 */
public class MavenTestRunner implements TestRunner {
    private static final Pattern FAILURES_PATTERN = Pattern.compile("Failures: (\\d+)");
    private static final Pattern COMPILATION_ERROR_PATTERN = Pattern.compile("COMPILATION ERROR", Pattern.CASE_INSENSITIVE);

    private final List<String> command;

    public MavenTestRunner(List<String> command) {
        this.command = new ArrayList<>(command);
    }

    public MavenTestRunner(String... command) {
        this.command = List.of(command);
    }

    @Override
    public FitnessResult runTests(Path projectRoot) throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder(command);
        builder.directory(projectRoot.toFile());
        builder.redirectErrorStream(true);
        Process process = builder.start();
        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append(System.lineSeparator());
            }
        }
        int exit = process.waitFor();
        String outputText = output.toString();
        boolean compilable = !COMPILATION_ERROR_PATTERN.matcher(outputText).find();
        int failingTests = parseFailingTests(outputText, exit);
        return new FitnessResult(compilable, failingTests, outputText);
    }

    static int parseFailingTests(String output, int exitCode) {
        Matcher matcher = FAILURES_PATTERN.matcher(output);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        // If Maven exits cleanly and we could not parse failures, assume zero.
        if (exitCode == 0) {
            return 0;
        }
        return Integer.MAX_VALUE;
    }
}
