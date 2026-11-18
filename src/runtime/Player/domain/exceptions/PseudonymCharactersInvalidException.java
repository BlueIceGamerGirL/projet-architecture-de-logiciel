package runtime.Player.domain.exceptions;

public class PseudonymCharactersInvalidException extends PlayerException {
    public PseudonymCharactersInvalidException() {
        super("Le pseudonyme ne peut contenir que des lettres, des chiffres et des tirets bas.");
    }
}
