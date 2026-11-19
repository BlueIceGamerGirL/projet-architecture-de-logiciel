package runtime.Player.api.dto;

import jakarta.validation.constraints.NotNull;

public record CreatePlayerRequest(@NotNull String pseudonym, @NotNull String email, @NotNull String password) {

}
