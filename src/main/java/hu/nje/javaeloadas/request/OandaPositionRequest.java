
package hu.nje.javaeloadas.request;

import hu.nje.javaeloadas.config.ForexConfig;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpRequest;

@Component
public class OandaPositionRequest {

    private final String apiUrl = ForexConfig.API_URL;
    private final String apiToken = ForexConfig.API_TOKEN;
    private final String accountId = ForexConfig.ACCOUNT_ID;

    public HttpRequest keszitNyitottPoziciokKeres() {

        String url = apiUrl
                + "/v3/accounts/"
                + accountId
                + "/openPositions";

        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiToken)
                .header("Accept", "application/json")
                .GET()
                .build();
    }

    public HttpRequest keszitNyitottTradeKeres() {

        String url = apiUrl
                + "/v3/accounts/"
                + accountId
                + "/openTrades";

        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiToken)
                .header("Accept", "application/json")
                .GET()
                .build();
    }
}
