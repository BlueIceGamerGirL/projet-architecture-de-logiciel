package runtime.Lobby.domain.exceptions;

public class AlreadyInLobbyException extends RuntimeException {
    public AlreadyInLobbyException() {
        super("Le joueur appartient déjà à un lobby ouvert.");
    }
}
