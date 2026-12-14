package runtime.Lobby.application.port;

import runtime.Lobby.domain.Lobby;
import java.util.UUID;

public interface LobbyRepository {

    void save(Lobby lobby);

    Lobby fetch(UUID lobbyUuid);

    boolean isPlayerInOpenLobby(UUID playerUuid);
}
