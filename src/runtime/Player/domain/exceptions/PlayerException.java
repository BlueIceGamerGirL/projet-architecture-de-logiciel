package runtime.Player.domain.exceptions;

public abstract class PlayerException extends RuntimeException {
    public PlayerException(String message) {
        super(message);
    }
}
