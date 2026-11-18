package runtime.Player.domain;

import runtime.Player.domain.exceptions.PseudonymCharactersInvalidException;
import runtime.Player.domain.exceptions.PseudonymLengthInvalidException;

public record Pseudonym(String value) {
    private static final int MIN_LENGTH = 3;
    private static final int MAX_LENGTH = 20;

    public Pseudonym {
        if (value.length() < MIN_LENGTH || value.length() > MAX_LENGTH) {
            throw new PseudonymLengthInvalidException();
        }

        if (!value.matches("[a-zA-Z0-9_]+")) {
            throw new PseudonymCharactersInvalidException();
        }
    }
}
