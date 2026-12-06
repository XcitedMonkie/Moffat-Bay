package moffatbay;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

// Handles requests for attraction information.
public class AttractionsController implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        // Only allow GET requests.
        if (!"GET".equals(exchange.getRequestMethod())) {
            exchange.getResponseHeaders().set("Allow", "GET");
            exchange.sendResponseHeaders(405, -1);
            exchange.close();
            return;
        }

        // Attraction information in JSON format.
        String json = """
            [
                {
                    "name": "Hiking",
                    "description": "Explore scenic trails and enjoy the natural beauty of the island.",
                    "image": "images/adventure-hiking.png"
                },
                {
                    "name": "Kayaking",
                    "description": "Explore the peaceful waters surrounding Moffat Bay Lodge.",
                    "image": "images/adventure-kayaking.jpg"
                },
                {
                    "name": "Scuba Diving",
                    "description": "Discover the underwater beauty of the Pacific Northwest.",
                    "image": "images/adventure-scuba-diving.jpg"
                },
                {
                    "name": "Whale Watching",
                    "description": "Enjoy the opportunity to see whales and other marine wildlife.",
                    "image": "images/adventure-whale-watching.jpg"
                },
                {
                    "name": "Fishing",
                    "description": "Spend a relaxing day fishing in the surrounding waters."
                },
                {
                    "name": "Zip-lining",
                    "description": "Experience an exciting outdoor adventure among the trees."
                }
            ]
            """;

        // Convert the JSON response into bytes.
        byte[] response = json.getBytes(StandardCharsets.UTF_8);

        // Tell the browser that the response is JSON.
        exchange.getResponseHeaders().set(
            "Content-Type", "application/json; charset=UTF-8"
        );

        // Send a successful response.
        exchange.sendResponseHeaders(200, response.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(response);
        }
    }
}