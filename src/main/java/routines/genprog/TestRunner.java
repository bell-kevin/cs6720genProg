package routines.genprog;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Contract for executing a test suite for a candidate mutation.
 */
public interface TestRunner {
    FitnessResult runTests(Path projectRoot) throws IOException, InterruptedException;
}
