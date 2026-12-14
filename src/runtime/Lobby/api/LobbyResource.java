package runtime.Lobby.api;

import runtime.Lobby.api.dto.LobbyResponse;
import runtime.Lobby.api.dto.LobbyPlayerResponse;
import runtime.Player.api.dto.ErrorResponse;
import runtime.Player.domain.Player;
import runtime.Lobby.domain.exceptions.PlayerNotFoundException;
import java.util.List;
import java.util.ArrayList;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import runtime.Lobby.application.CreateLobbyUseCase;
import runtime.Lobby.domain.Lobby;
import java.net.URI;
import java.util.UUID;

@Path("/lobbies")
public class LobbyResource {

    private final CreateLobbyUseCase createLobbyUseCase;

    public LobbyResource(CreateLobbyUseCase createLobbyUseCase) {
        this.createLobbyUseCase = createLobbyUseCase;
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response createLobby(@Context HttpHeaders headers) {
        String authorization = headers.getHeaderString(HttpHeaders.AUTHORIZATION);

        if (authorization == null || !authorization.startsWith("Bearer ")) {
            return notAuthenticated();
        }

        UUID playerUuid;

        try {
            playerUuid = UUID.fromString(authorization.substring(7));
        } catch (IllegalArgumentException e) {
            return notAuthenticated();
        }

        Lobby lobby;

        try {
            lobby = createLobbyUseCase.execute(playerUuid);
        } catch (PlayerNotFoundException e) {
            return notAuthenticated();
        }

        return Response.created(URI.create("/lobbies/" + lobby.getLobbyUuid()))
                .entity(toResponse(lobby))
                .build();
    }

    private Response notAuthenticated() {
        return Response.status(401)
                .entity(new ErrorResponse(
                        "NOT_AUTHENTICATED",
                        "Le joueur n'est pas authentifié."
                ))
                .build();
    }

    private LobbyResponse toResponse(Lobby lobby) {
        List<LobbyPlayerResponse> players = new ArrayList<>();

        for (Player player : lobby.getPlayersInLobby()) {
            players.add(new LobbyPlayerResponse(
                    player.getPlayerUuid(),
                    player.getPseudonym().value(),
                    null
            ));
        }

        return new LobbyResponse(
                lobby.getLobbyUuid(),
                lobby.getState(),
                lobby.getHost().getPlayerUuid(),
                players,
                lobby.getAvailableSeats()
        );
    }
}