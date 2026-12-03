import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8081), 0
        );

        server.createContext("/", exchange -> {
            byte[] response = Files.readAllBytes(
                Path.of("public/index.html")
            );

            exchange.getResponseHeaders()
                .set("Content-Type", "text/html; charset=UTF-8");

            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });

        server.start();
        System.out.println("Server running on port 8081");
    }
}
