package routines.genprog;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Applies mutation operators to a set of source lines.
 */
public class MutationEngine {
    private final List<MutationType> availableMutations;

    public MutationEngine(List<MutationType> availableMutations) {
        this.availableMutations = new ArrayList<>(availableMutations);
    }

    public MutationEngine() {
        this(List.of(MutationType.values()));
    }

    /**
     * Attempts to mutate a specific line. If the mutation makes no change, the
     * original list is returned.
     */
    public List<String> mutateLine(List<String> lines, int lineIndex, Random random) {
        if (lines.isEmpty() || lineIndex < 0 || lineIndex >= lines.size() || availableMutations.isEmpty()) {
            return lines;
        }
        MutationType mutation = availableMutations.get(random.nextInt(availableMutations.size()));
        String original = lines.get(lineIndex);
        String mutated = mutation.apply(original, random);
        if (original.equals(mutated)) {
            return lines;
        }
        List<String> mutatedLines = new ArrayList<>(lines);
        mutatedLines.set(lineIndex, mutated);
        return mutatedLines;
    }
}
