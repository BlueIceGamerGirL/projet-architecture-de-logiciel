package runtime.Player.application;

public record CreatePlayerCommand(String pseudonym, String email, String password) {
}
