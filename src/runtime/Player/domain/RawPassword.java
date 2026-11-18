package runtime.Player.domain;

import runtime.Player.domain.exceptions.PasswordTooShortException;

public record RawPassword(String value) {
    private static final int MIN_LENGTH = 8;

    public RawPassword {
        if (value.length() < MIN_LENGTH) {
            throw new PasswordTooShortException();
        }
    }

    @Override
    public String toString() {
        return "RawPassword[****]";
    }
}
