package runtime.Player.api.mapper;

import runtime.Player.api.dto.PlayerResponse;
import runtime.Player.application.PlayerOutput;

public class PlayerResponseMapper {

    public PlayerResponseMapper(){}

    public PlayerResponse toResponse(PlayerOutput playerOutput) {
        return new PlayerResponse(playerOutput.id(), playerOutput.pseudonym(), playerOutput.email());
    }
}
