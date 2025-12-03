package routines.genprog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class GenProgRepairerTest {

    @Test
    void repairsBooleanBugWithStubRunner() throws IOException, InterruptedException {
        Path tempDir = Files.createTempDirectory("genprog-test");
        Path sourceFile = tempDir.resolve("Sample.java");
        Files.write(sourceFile, List.of(
                "public class Sample {",
                "  public boolean isOk() {",
                "    return false;",
                "  }",
                "}"
        ));

        TestRunner stubRunner = projectRoot -> {
            List<String> lines = Files.readAllLines(sourceFile);
            boolean broken = lines.stream().anyMatch(line -> line.contains("return false"));
            int failing = broken ? 1 : 0;
            return new FitnessResult(true, failing, "stub");
        };

        GenProgRepairer repairer = new GenProgRepairer(
                tempDir,
                sourceFile,
                5,
                3,
                3,
                new MutationEngine(List.of(MutationType.BOOLEAN_CONSTANT)),
                stubRunner,
                new Random(0)
        );

        RepairOutcome outcome = repairer.repair();
        assertTrue(outcome.isSuccess(), "Expected the stub runner to declare success");
        List<String> repairedLines = Files.readAllLines(sourceFile);
        assertEquals("    return true;", repairedLines.get(2));
    }
}
