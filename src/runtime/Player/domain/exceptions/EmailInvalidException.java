package runtime.Player.domain.exceptions;

public class EmailInvalidException extends PlayerException {
    public EmailInvalidException() {
        super("Le courriel est invalide.");
    }
}
