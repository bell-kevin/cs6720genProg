package routines.genprog;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MavenTestRunnerTest {

    @Test
    void parsesFailingTestsFromOutput() {
        String output = "Tests run: 17, Failures: 1, Errors: 0, Skipped: 0";
        int failing = MavenTestRunner.parseFailingTests(output, 1);
        assertEquals(1, failing);
    }

    @Test
    void assumesZeroOnSuccessWhenNoParse() {
        String output = "BUILD SUCCESS";
        int failing = MavenTestRunner.parseFailingTests(output, 0);
        assertEquals(0, failing);
    }
}
