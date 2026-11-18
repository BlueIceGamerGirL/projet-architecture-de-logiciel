package runtime.Player.domain.exceptions;

public class PseudonymTakenException extends PlayerException {
    public PseudonymTakenException() {
        super("Ce pseudonyme est déjà utilisé.");
    }
}
