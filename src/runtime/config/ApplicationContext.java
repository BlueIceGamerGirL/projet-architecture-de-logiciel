package runtime.config;

import org.glassfish.jersey.server.ResourceConfig;
import runtime.Player.PlayerInstaller;

public final class ApplicationContext {
    private ApplicationContext(){}

    public static ResourceConfig createResourceConfig() {
        ResourceConfig resourceConfig = new ResourceConfig();
        new PlayerInstaller().install(resourceConfig);
        return resourceConfig;
    }
}
