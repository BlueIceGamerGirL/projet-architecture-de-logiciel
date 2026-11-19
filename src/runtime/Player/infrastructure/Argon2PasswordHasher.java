package runtime.Player.infrastructure;

import com.password4j.Password;
import runtime.Player.application.port.PasswordHasher;

public class Argon2PasswordHasher implements PasswordHasher {
    @Override
    public String hash(String rawPassword) {
        return Password.hash(rawPassword).addRandomSalt().withArgon2().getResult();
    }

    @Override
    public boolean verify(String rawPassword, String hashedPassword) {
        return Password.check(rawPassword, hashedPassword).withArgon2();
    }
}
