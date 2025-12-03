package routines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Validates card numbers against one or more {@link CodeValidator}s.
 */
public class CreditCardValidator {
    private final List<CodeValidator> cardTypes = new ArrayList<>();

    public CreditCardValidator() {
        this(new LuhnValidator());
    }

    public CreditCardValidator(CodeValidator... validators) {
        if (validators != null) {
            Collections.addAll(cardTypes, validators);
        }
    }

    public List<CodeValidator> getCardTypes() {
        return Collections.unmodifiableList(cardTypes);
    }

    public void addCardType(CodeValidator validator) {
        Objects.requireNonNull(validator, "validator");
        cardTypes.add(validator);
    }

    public boolean isValid(String card) {
        if (card == null || card.length() == 0) {
            return false;
        }
        for (CodeValidator cardType : cardTypes) {
            if (cardType.isValid(card)) {
                return true;
            }
        }
        return false;
    }
}
