package runtime.Player.application.port;

import runtime.Player.domain.Email;
import runtime.Player.domain.Player;
import runtime.Player.domain.Pseudonym;

import java.util.UUID;

public interface PlayerRepository {
    public void save (Player player);

    public Player fetch(UUID uuid);

    public boolean isPseudonymTaken (Pseudonym pseudonym);

    public boolean isEmailTaken (Email email);

}
