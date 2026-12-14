package runtime.Lobby.api.dto;

import jakarta.json.bind.annotation.JsonbNillable;
import java.util.UUID;

@JsonbNillable
public record LobbyPlayerResponse(
        UUID playerId,
        String pseudonym,
        Object hero
) {
}