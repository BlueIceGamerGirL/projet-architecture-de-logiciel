package runtime.Player.domain;

import runtime.Player.domain.exceptions.EmailInvalidException;

public record Email(String value) {
    public Email {
        if (!value.matches("[a-zA-Z0-9._-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9.-]+"))
            throw new EmailInvalidException();
    }
}
