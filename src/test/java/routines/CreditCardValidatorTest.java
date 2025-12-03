package routines;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreditCardValidatorTest {
    private CreditCardValidator validator;

    @BeforeEach
    void setUp() {
        validator = new CreditCardValidator();
    }

    @Test
    void returnsFalseForNullOrEmptyInput() {
        assertFalse(validator.isValid(null));
        assertFalse(validator.isValid(""));
    }

    @Test
    void validatesTypicalLuhnCompliantNumber() {
        assertTrue(validator.isValid("4111111111111111"));
    }

    @Test
    void rejectsNumberWithBadChecksum() {
        assertFalse(validator.isValid("4111111111111112"));
    }

    @Test
    void supportsCustomValidator() {
        CreditCardValidator custom = new CreditCardValidator(card -> card != null && card.startsWith("777"));
        assertTrue(custom.isValid("77712345"));
        assertFalse(custom.isValid("123"));
    }
}
