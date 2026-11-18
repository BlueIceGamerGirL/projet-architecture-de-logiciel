package runtime.Player.domain.exceptions;

public class PseudonymLengthInvalidException extends PlayerException {
    public PseudonymLengthInvalidException() {
        super("Le pseudonyme doit contenir entre 3 et 20 caractères.");
    }
}
