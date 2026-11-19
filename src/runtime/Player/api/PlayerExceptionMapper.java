package runtime.Player.api;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import runtime.Player.api.dto.ErrorResponse;
import runtime.Player.domain.exceptions.*;

@Provider
public class PlayerExceptionMapper implements ExceptionMapper<PlayerException> {
    @Override
    public Response toResponse(PlayerException playerException) {
        if (playerException instanceof PseudonymLengthInvalidException || playerException instanceof PseudonymCharactersInvalidException || playerException instanceof EmailInvalidException) {
            return buildError(400, "INVALID_REQUEST", playerException);
        } else if (playerException instanceof PseudonymTakenException) {
            return buildError(409, "PSEUDONYM_TAKEN", playerException);
        } else if (playerException instanceof EmailTakenException) {
            return buildError(409, "EMAIL_TAKEN", playerException);
        } else if (playerException instanceof PasswordTooShortException) {
            return buildError(422, "PASSWORD_TOO_SHORT", playerException);
        }

        return buildError(500, "INTERNAL_ERROR", playerException);
    }

    private Response buildError(int status, String errorCode, PlayerException playerException) {
        ErrorResponse errorResponse = new ErrorResponse(errorCode, playerException.getMessage());
        return Response.status(status).entity(errorResponse).build();
    }
}
