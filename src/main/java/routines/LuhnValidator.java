package routines;

/**
 * Performs a basic Luhn checksum validation for card numbers.
 */
public class LuhnValidator implements CodeValidator {

    @Override
    public boolean isValid(String card) {
        if (card == null || card.isBlank()) {
            return false;
        }
        int sum = 0;
        boolean doubleDigit = false;
        for (int i = card.length() - 1; i >= 0; i--) {
            char c = card.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
            int digit = c - '0';
            if (doubleDigit) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
            doubleDigit = !doubleDigit;
        }
        return sum % 10 == 0 && card.length() >= 13 && card.length() <= 19;
    }
}
