
package runtime.Lobby.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import runtime.Lobby.domain.exceptions.AlreadyInLobbyException;
import runtime.Lobby.domain.exceptions.PlayerNotFoundException;
import runtime.Player.api.dto.ErrorResponse;

@Provider
public class LobbyExceptionMapper implements ExceptionMapper<RuntimeException> {

    @Override
    public Response toResponse(RuntimeException exception) {

        if (exception instanceof AlreadyInLobbyException) {
            return buildError(409, "ALREADY_IN_LOBBY", exception);
        }

        if (exception instanceof PlayerNotFoundException) {
            return buildError(404, "PLAYER_NOT_FOUND", exception);
        }

        return buildError(500, "INTERNAL_ERROR", exception);
    }

    private Response buildError(int status, String errorCode, RuntimeException exception) {
        ErrorResponse errorResponse = new ErrorResponse(errorCode, exception.getMessage());

        return Response.status(status)
                .entity(errorResponse)
                .build();
    }
}
