package routines;

/**
 * Simple contract used by {@link CreditCardValidator} to validate card numbers.
 */
public interface CodeValidator {
    /**
     * @param card the card number to validate
     * @return true when the card number is considered valid by this validator
     */
    boolean isValid(String card);
}
