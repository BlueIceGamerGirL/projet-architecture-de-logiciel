package runtime.config;

import org.glassfish.jersey.server.ResourceConfig;
import runtime.Player.PlayerInstaller;
import runtime.Lobby.LobbyInstaller;
import runtime.Player.application.port.PlayerRepository;
import runtime.Player.infrastructure.InMemoryPlayerRepository;

public final class ApplicationContext {
    private ApplicationContext(){}

    public static ResourceConfig createResourceConfig() {
        ResourceConfig resourceConfig = new ResourceConfig();
        PlayerRepository playerRepository = new InMemoryPlayerRepository();

        new PlayerInstaller().install(resourceConfig, playerRepository);
        new LobbyInstaller().install(resourceConfig, playerRepository);

        return resourceConfig;
    }
}