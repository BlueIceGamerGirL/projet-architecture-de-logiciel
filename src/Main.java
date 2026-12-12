import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import runtime.config.ApplicationContext;

import java.net.URI;

public class Main{
    public static void main(String[] args){
        URI baseUri = URI.create("http://localhost:8080/");
        GrizzlyHttpServerFactory.createHttpServer(baseUri, ApplicationContext.createResourceConfig());
        System.out.println("Serveur démarré");
    }
}