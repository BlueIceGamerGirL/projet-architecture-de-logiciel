package runtime.Player.domain.exceptions;

public class PasswordTooShortException extends PlayerException {
    public PasswordTooShortException() {
        super("Le mot de passe doit contenir un minimum de 8 caractères.");
    }
}
