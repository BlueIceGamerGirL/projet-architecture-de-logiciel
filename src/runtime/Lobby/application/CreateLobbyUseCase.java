package runtime.Lobby.application;

import runtime.Lobby.domain.exceptions.AlreadyInLobbyException;
import runtime.Lobby.domain.exceptions.PlayerNotFoundException;
import runtime.Lobby.application.port.LobbyRepository;
import runtime.Lobby.domain.Lobby;
import runtime.Player.application.port.PlayerRepository;
import runtime.Player.domain.Player;
import java.util.UUID;


public class CreateLobbyUseCase {

    private final LobbyRepository lobbyRepository;
    private final PlayerRepository playerRepository;

    public CreateLobbyUseCase(
            LobbyRepository lobbyRepository,
            PlayerRepository playerRepository) {

        this.lobbyRepository = lobbyRepository;
        this.playerRepository = playerRepository;
    }

    public Lobby execute(UUID playerUuid) {

        Player player = playerRepository.fetch(playerUuid);

        if (player == null) {
            throw new PlayerNotFoundException();
        }

        if (lobbyRepository.isPlayerInOpenLobby(playerUuid)) {
            throw new AlreadyInLobbyException();
        }

        Lobby lobby = new Lobby(player);

        lobbyRepository.save(lobby);

        return lobby;
    }
}
