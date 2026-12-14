package runtime.Lobby;

import org.glassfish.jersey.server.ResourceConfig;
import runtime.Lobby.api.LobbyExceptionMapper;
import runtime.Lobby.api.LobbyResource;
import runtime.Lobby.application.CreateLobbyUseCase;
import runtime.Lobby.application.port.LobbyRepository;
import runtime.Lobby.infrastructure.InMemoryLobbyRepository;
import runtime.Player.application.port.PlayerRepository;

public class LobbyInstaller {
    public void install(ResourceConfig resourceConfig, PlayerRepository playerRepository) {
        LobbyRepository lobbyRepository = new InMemoryLobbyRepository();
        CreateLobbyUseCase createLobbyUseCase = new CreateLobbyUseCase(lobbyRepository, playerRepository);
        LobbyResource lobbyResource = new LobbyResource(createLobbyUseCase);

        resourceConfig.register(lobbyResource);
        resourceConfig.register(new LobbyExceptionMapper());
    }
}