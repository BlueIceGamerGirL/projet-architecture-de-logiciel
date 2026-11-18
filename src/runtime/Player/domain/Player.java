package runtime.Player.domain;

import java.util.Objects;
import java.util.UUID;

public class Player {
    private final UUID playerUuid;
    private final Pseudonym pseudonym;
    private final Email email;
    private final String hashedPassword;

    public Player(UUID playerUuid, Pseudonym pseudonym, Email email, String hashedPassword) {
        this.playerUuid = playerUuid;
        this.pseudonym = pseudonym;
        this.email = email;
        this.hashedPassword = hashedPassword;
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerUuid);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Player)) {
            return false;
        }
        return Objects.equals(this.playerUuid, ((Player) obj).playerUuid);
    }

    public UUID getPlayerUuid() {
        return playerUuid;
    }

    public Pseudonym getPseudonym() {
        return pseudonym;
    }

    public Email getEmail() {
        return email;
    }
}