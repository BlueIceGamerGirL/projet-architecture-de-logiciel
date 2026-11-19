package runtime.Player;

import org.glassfish.jersey.server.ResourceConfig;
import runtime.Player.api.ConstraintViolationExceptionMapper;
import runtime.Player.api.PlayerExceptionMapper;
import runtime.Player.api.PlayerResource;
import runtime.Player.api.mapper.PlayerResponseMapper;
import runtime.Player.application.CreatePlayerUseCase;
import runtime.Player.application.port.PasswordHasher;
import runtime.Player.application.port.PlayerRepository;
import runtime.Player.infrastructure.Argon2PasswordHasher;
import runtime.Player.infrastructure.InMemoryPlayerRepository;

public class PlayerInstaller {
    public void install(ResourceConfig resourceConfig) {
        PlayerRepository playerRepository = new InMemoryPlayerRepository();
        PasswordHasher passwordHasher = new Argon2PasswordHasher();
        CreatePlayerUseCase createPlayerUseCase = new CreatePlayerUseCase(playerRepository, passwordHasher);
        PlayerResource playerResource = new PlayerResource(new PlayerResponseMapper(), createPlayerUseCase);
        resourceConfig.register(playerResource);
        resourceConfig.register(new  PlayerExceptionMapper());
        resourceConfig.register(new ConstraintViolationExceptionMapper());
    }
}
