package runtime.Lobby.domain.exceptions;

public class PlayerNotFoundException extends RuntimeException {
    public PlayerNotFoundException() {
        super("Le joueur est introuvable.");
    }
}
