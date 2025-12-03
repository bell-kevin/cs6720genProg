package routines.genprog;

/**
 * Encapsulates the outcome of running a test command against a mutated
 * candidate.
 */
public class FitnessResult {
    private final boolean compilable;
    private final int failingTests;
    private final String output;

    public FitnessResult(boolean compilable, int failingTests, String output) {
        this.compilable = compilable;
        this.failingTests = failingTests;
        this.output = output;
    }

    public boolean isCompilable() {
        return compilable;
    }

    public int getFailingTests() {
        return failingTests;
    }

    public String getOutput() {
        return output;
    }
}
