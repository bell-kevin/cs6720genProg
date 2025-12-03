package routines.genprog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MutationEngineTest {

    @Test
    void togglesBooleanConstant() {
        MutationEngine engine = new MutationEngine(List.of(MutationType.BOOLEAN_CONSTANT));
        List<String> lines = List.of("return false;");
        List<String> mutated = engine.mutateLine(lines, 0, new Random(0));
        assertEquals("return true;", mutated.get(0));
    }

    @Test
    void deletesStatement() {
        MutationEngine engine = new MutationEngine(List.of(MutationType.DELETE_STATEMENT));
        List<String> lines = List.of("int count = 1;");
        List<String> mutated = engine.mutateLine(lines, 0, new Random(0));
        assertEquals("// deleted by GenProg mutation", mutated.get(0));
    }

    @Test
    void changesBooleanOperator() {
        MutationEngine engine = new MutationEngine(List.of(MutationType.BOOLEAN_OPERATOR));
        List<String> lines = List.of("if (i < 10)");
        List<String> mutated = engine.mutateLine(lines, 0, new Random(1));
        assertNotEquals(lines.get(0), mutated.get(0));
    }
}
