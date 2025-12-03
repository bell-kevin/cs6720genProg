package routines.genprog;

import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Supported mutation operators inspired by the simplified GenProg configuration
 * for the course assignment.
 */
public enum MutationType {
    ARITHMETIC_OPERATOR {
        @Override
        public String apply(String line, Random random) {
            return replaceFirst(line, List.of("+", "-", "*", "/", "%"), random);
        }
    },
    BOOLEAN_OPERATOR {
        private final List<String> operators = List.of("<=", ">=", "==", "!=", "<", ">", "&&", "||");

        @Override
        public String apply(String line, Random random) {
            return replaceFirst(line, operators, random);
        }
    },
    DELETE_STATEMENT {
        @Override
        public String apply(String line, Random random) {
            return "// deleted by GenProg mutation";
        }
    },
    BOOLEAN_CONSTANT {
        @Override
        public String apply(String line, Random random) {
            Matcher matcher = BOOLEAN_PATTERN.matcher(line);
            if (matcher.find()) {
                String constant = matcher.group();
                String replacement = constant.equals("true") ? "false" : "true";
                return new StringBuilder(line).replace(matcher.start(), matcher.end(), replacement).toString();
            }
            return line;
        }
    },
    TOGGLE_NEGATION {
        @Override
        public String apply(String line, Random random) {
            int ifIndex = line.indexOf("if (");
            if (ifIndex >= 0) {
                int bangIndex = line.indexOf('!', ifIndex);
                if (bangIndex == -1 || bangIndex > line.indexOf(')', ifIndex)) {
                    return line.replaceFirst("if \\(", "if (!");
                }
                return line.substring(0, bangIndex) + line.substring(bangIndex + 1);
            }
            return line;
        }
    };

    private static final Pattern BOOLEAN_PATTERN = Pattern.compile("\\b(true|false)\\b");

    public abstract String apply(String line, Random random);

    protected static String replaceFirst(String line, List<String> operators, Random random) {
        int matchStart = -1;
        String matched = null;
        for (String op : operators) {
            int index = line.indexOf(op);
            if (index >= 0 && (matched == null || index < matchStart)) {
                matchStart = index;
                matched = op;
            }
        }
        if (matched == null) {
            return line;
        }
        String replacement = matched;
        if (operators.size() > 1) {
            while (replacement.equals(matched)) {
                replacement = operators.get(random.nextInt(operators.size()));
            }
        }
        return new StringBuilder(line)
                .replace(matchStart, matchStart + matched.length(), replacement)
                .toString();
    }
}
