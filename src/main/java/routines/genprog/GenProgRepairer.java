package routines.genprog;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * A lightweight, single-file implementation of the simplified GenProg
 * algorithm. It mutates the target file directly but preserves the best-known
 * candidate between generations and restores the original content when no
 * improvement is found.
 */
public class GenProgRepairer {
    private final Path projectRoot;
    private final Path sourceFile;
    private final int candidateLines;
    private final int generations;
    private final int mutationsPerLine;
    private final MutationEngine mutationEngine;
    private final TestRunner testRunner;
    private final Random random;

    public GenProgRepairer(Path projectRoot, Path sourceFile, int candidateLines,
                           int generations, int mutationsPerLine,
                           MutationEngine mutationEngine, TestRunner testRunner,
                           Random random) {
        this.projectRoot = projectRoot;
        this.sourceFile = sourceFile;
        this.candidateLines = candidateLines;
        this.generations = generations;
        this.mutationsPerLine = mutationsPerLine;
        this.mutationEngine = mutationEngine;
        this.testRunner = testRunner;
        this.random = random;
    }

    public RepairOutcome repair() throws IOException, InterruptedException {
        List<String> originalLines = Files.readAllLines(sourceFile);
        List<String> currentBest = new ArrayList<>(originalLines);

        FitnessResult baseline = testRunner.runTests(projectRoot);
        int bestFailing = baseline.getFailingTests();
        int originalFailing = bestFailing;

        for (int generation = 0; generation < generations && bestFailing > 0; generation++) {
            for (int lineIndex : targetLineIndexes(currentBest)) {
                for (int attempt = 0; attempt < mutationsPerLine && bestFailing > 0; attempt++) {
                    List<String> mutatedLines = mutationEngine.mutateLine(currentBest, lineIndex, random);
                    if (mutatedLines.equals(currentBest)) {
                        continue;
                    }
                    Files.write(sourceFile, mutatedLines);
                    FitnessResult result = testRunner.runTests(projectRoot);
                    if (result.isCompilable() && result.getFailingTests() <= bestFailing) {
                        bestFailing = result.getFailingTests();
                        currentBest = mutatedLines;
                    } else {
                        Files.write(sourceFile, currentBest);
                    }
                }
            }
        }

        if (bestFailing <= originalFailing) {
            Files.write(sourceFile, currentBest);
        } else {
            Files.write(sourceFile, originalLines);
        }

        boolean success = bestFailing == 0;
        String details = success ? "All tests passed" : "Remaining failing tests: " + bestFailing;
        return new RepairOutcome(success, bestFailing, details);
    }

    private List<Integer> targetLineIndexes(List<String> lines) {
        return random.ints(0, lines.size())
                .distinct()
                .limit(Math.min(candidateLines, lines.size()))
                .boxed()
                .collect(Collectors.toList());
    }
}
