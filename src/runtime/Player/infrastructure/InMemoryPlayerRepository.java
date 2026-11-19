package runtime.Player.infrastructure;

import runtime.Player.application.port.PlayerRepository;
import runtime.Player.domain.Email;
import runtime.Player.domain.Player;
import runtime.Player.domain.Pseudonym;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InMemoryPlayerRepository implements PlayerRepository {
    private final Map<UUID, Player> players = new HashMap<>();

    @Override
    public void save(Player player) {
        players.put(player.getPlayerUuid(), player);
    }

    @Override
    public Player fetch(UUID uuid) {
        return players.get(uuid);
    }

    @Override
    public boolean isPseudonymTaken(Pseudonym pseudonym) {
        for (Player existingPlayer : players.values()) {
            if (existingPlayer.getPseudonym().value().equalsIgnoreCase(pseudonym.value())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isEmailTaken(Email email) {
        for (Player existingPlayer : players.values()) {
            if (existingPlayer.getEmail().value().equalsIgnoreCase(email.value())) {
                return true;
            }
        }
        return false;
    }
}
