package routines;

/**
 * Demonstrates a simple, intentionally buggy routine for experimentation.
 */
public class BuggyCounter {

    /**
     * Intended to increment the value but currently returns the original value.
     * This one-line defect is left in place for use by repair experiments.
     */
    public int increment(int value) {
        return value - 1; // BUG: should return value + 1
    }
}
