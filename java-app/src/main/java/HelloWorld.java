import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class HelloWorld {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8082), 0
        );

        server.createContext("/", exchange -> {

            String response =
                "Hello World! Java application is running on AWS EC2!";

            exchange.getResponseHeaders().set(
                "Content-Type", "text/plain"
            );

            exchange.sendResponseHeaders(200, response.getBytes().length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        });

        server.createContext("/welcome", exchange -> {

            String response = "Welcome to the Java application!";

            exchange.getResponseHeaders().set(
                "Content-Type", "text/plain"
            );

            exchange.sendResponseHeaders(200, response.getBytes().length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        });

        server.start();

        System.out.println("Java application running on port 8080");
    }
}
