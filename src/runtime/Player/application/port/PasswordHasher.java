package runtime.Player.application.port;

public interface PasswordHasher {
    String hash(String rawPassword);

    boolean verify(String rawPassword, String hashedPassword);
}
