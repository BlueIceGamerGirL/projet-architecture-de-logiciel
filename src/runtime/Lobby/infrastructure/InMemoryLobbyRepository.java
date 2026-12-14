package runtime.Lobby.infrastructure;

import runtime.Lobby.application.port.LobbyRepository;
import runtime.Lobby.domain.Lobby;
import runtime.Player.domain.Player;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InMemoryLobbyRepository implements LobbyRepository {

    private final Map<UUID, Lobby> lobbies = new HashMap<>();

    @Override
    public void save(Lobby lobby) {
        lobbies.put(lobby.getLobbyUuid(), lobby);
    }

    @Override
    public Lobby fetch(UUID lobbyUuid) {
        return lobbies.get(lobbyUuid);
    }

    @Override
    public boolean isPlayerInOpenLobby(UUID playerUuid) {
        for (Lobby lobby : lobbies.values()) {

            if (lobby.getState().equals("OPEN")) {

                for (Player player : lobby.getPlayersInLobby()) {

                    if (player.getPlayerUuid().equals(playerUuid)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
