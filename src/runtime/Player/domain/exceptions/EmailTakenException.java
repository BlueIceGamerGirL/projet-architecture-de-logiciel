package runtime.Player.domain.exceptions;

public class EmailTakenException extends PlayerException {
    public EmailTakenException() {
        super("Ce courriel est déjà utilisé.");
    }
}
