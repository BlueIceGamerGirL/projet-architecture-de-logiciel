package runtime.Lobby.api.dto;

import java.util.List;
import java.util.UUID;

public record LobbyResponse(
        UUID id,
        String state,
        UUID hostId,
        List<LobbyPlayerResponse> players,
        int availableSeats
) {
}
