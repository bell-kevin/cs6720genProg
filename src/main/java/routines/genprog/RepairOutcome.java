package routines.genprog;

/**
 * Describes the result of attempting to repair a program.
 */
public class RepairOutcome {
    private final boolean success;
    private final int failingTests;
    private final String details;

    public RepairOutcome(boolean success, int failingTests, String details) {
        this.success = success;
        this.failingTests = failingTests;
        this.details = details;
    }

    public boolean isSuccess() {
        return success;
    }

    public int getFailingTests() {
        return failingTests;
    }

    public String getDetails() {
        return details;
    }
}
