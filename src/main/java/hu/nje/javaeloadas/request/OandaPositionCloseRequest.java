
package hu.nje.javaeloadas.request;

import hu.nje.javaeloadas.config.ForexConfig;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpRequest;

@Component
public class OandaPositionCloseRequest {

    private static final String PRACTICE_API =
            "https://api-fxpractice.oanda.com";

    private final String apiUrl = ForexConfig.API_URL;
    private final String apiToken = ForexConfig.API_TOKEN;
    private final String accountId = ForexConfig.ACCOUNT_ID;

    private void ellenorizPracticeKornyezet() {

        if (!PRACTICE_API.equals(apiUrl)) {
            throw new IllegalStateException(
                    "Pozíciózárás csak OANDA Practice környezetben engedélyezett."
            );
        }
    }

    public HttpRequest keszitPozicioZaras(
            String devizapar,
            String irany) {

        ellenorizPracticeKornyezet();

        if (devizapar == null ||
                !devizapar.matches("[A-Z]{3}_[A-Z]{3}")) {
            throw new IllegalArgumentException(
                    "Érvénytelen devizapár."
            );
        }

        String jsonBody;

        if ("long".equalsIgnoreCase(irany)) {
            jsonBody = "{\"longUnits\":\"ALL\"}";

        } else if ("short".equalsIgnoreCase(irany)) {
            jsonBody = "{\"shortUnits\":\"ALL\"}";

        } else {
            throw new IllegalArgumentException(
                    "Az irány csak long vagy short lehet."
            );
        }

        String url = apiUrl
                + "/v3/accounts/"
                + accountId
                + "/positions/"
                + devizapar
                + "/close";

        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiToken)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();
    }
    public HttpRequest keszitTradeZaras(long tradeId) {

        ellenorizPracticeKornyezet();

        if (tradeId <= 0) {
            throw new IllegalArgumentException(
                    "A tradeId csak pozitív egész szám lehet."
            );
        }

        String url = apiUrl
                + "/v3/accounts/"
                + accountId
                + "/trades/"
                + tradeId
                + "/close";

        String jsonBody = "{\"units\":\"ALL\"}";

        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiToken)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();
    }
}
