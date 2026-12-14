package runtime.Lobby.domain;

import runtime.Player.domain.Player;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Lobby {

    private final UUID lobbyUuid;
    private final Player host;
    private final ArrayList<Player> playersInLobby;
    private final int maxPlayers = 4;
    private String state;

    public Lobby(Player player) {
        this.lobbyUuid = UUID.randomUUID();
        this.host = player;
        this.playersInLobby = new ArrayList<>();
        this.playersInLobby.add(player);
        this.state = "OPEN";
    }

    public UUID getLobbyUuid() {
        return lobbyUuid;
    }

    public Player getHost() {
        return host;
    }

    public List<Player> getPlayersInLobby() {
        return List.copyOf(playersInLobby);
    }

    public String getState() {
        return state;
    }

    public int getAvailableSeats() {
        return maxPlayers - playersInLobby.size();
    }
}
