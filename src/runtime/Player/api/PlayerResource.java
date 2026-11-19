package runtime.Player.api;

import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import runtime.Player.api.dto.CreatePlayerRequest;
import runtime.Player.api.dto.PlayerResponse;
import runtime.Player.api.mapper.PlayerResponseMapper;
import runtime.Player.application.CreatePlayerCommand;
import runtime.Player.application.CreatePlayerUseCase;
import runtime.Player.application.PlayerOutput;

import java.net.URI;

@Path("/players")

public class PlayerResource {
    private final CreatePlayerUseCase createPlayerUseCase;
    private final PlayerResponseMapper playerResponseMapper;

    public PlayerResource(PlayerResponseMapper playerResponseMapper, CreatePlayerUseCase createPlayerUseCase) {
        this.createPlayerUseCase = createPlayerUseCase;
        this.playerResponseMapper = playerResponseMapper;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createPlayer(@Valid CreatePlayerRequest request) {
        CreatePlayerCommand command = new CreatePlayerCommand(request.pseudonym(), request.email(), request.password());
        PlayerOutput output = createPlayerUseCase.execute(command);
        PlayerResponse response = playerResponseMapper.toResponse(output);
        return Response.created(URI.create("/players/" + response.id())).entity(response).build();
    }
}
