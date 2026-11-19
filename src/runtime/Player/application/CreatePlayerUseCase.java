package runtime.Player.application;

import runtime.Player.application.port.PasswordHasher;
import runtime.Player.application.port.PlayerRepository;
import runtime.Player.domain.Email;
import runtime.Player.domain.Player;
import runtime.Player.domain.Pseudonym;
import runtime.Player.domain.RawPassword;
import runtime.Player.domain.exceptions.EmailTakenException;
import runtime.Player.domain.exceptions.PseudonymTakenException;

import java.util.UUID;

public class CreatePlayerUseCase {
    private final PlayerRepository playerRepository;
    private final PasswordHasher passwordHasher;

    public CreatePlayerUseCase(PlayerRepository playerRepository, PasswordHasher passwordHasher) {
        this.playerRepository = playerRepository;
        this.passwordHasher = passwordHasher;
    }

    public PlayerOutput execute(CreatePlayerCommand command) {
        UUID newPlayerId = UUID.randomUUID();

        Pseudonym pseudonym = new Pseudonym(command.pseudonym());
        Email email = new Email(command.email());
        RawPassword rawPassword = new RawPassword(command.password());

        if (playerRepository.isPseudonymTaken(pseudonym)) {
            throw new PseudonymTakenException();
        }

        if (playerRepository.isEmailTaken(email)) {
            throw new EmailTakenException();
        }

        String hashedPassword = passwordHasher.hash(rawPassword.value());
        Player newPlayer = new Player(newPlayerId, pseudonym, email, hashedPassword);
        playerRepository.save(newPlayer);

        return new PlayerOutput(newPlayerId.toString(), pseudonym.value(), email.value());
    }
}
