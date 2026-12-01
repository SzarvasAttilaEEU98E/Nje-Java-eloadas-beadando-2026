package hu.nje.javaeloadas.request;

import hu.nje.javaeloadas.config.ForexConfig;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpRequest;

@Component
public class OandaAccountRequest {

    private final String apiUrl = ForexConfig.API_URL;
    private final String apiToken = ForexConfig.API_TOKEN;
    private final String accountId = ForexConfig.ACCOUNT_ID;


    // Gyakorló számlák listájának lekérdezése
    public HttpRequest keszitSzamlaKeres() {

        return HttpRequest.newBuilder()
                .uri(URI.create(apiUrl + "/v3/accounts"))
                .header("Authorization", "Bearer " + apiToken)
                .header("Accept", "application/json")
                .GET()
                .build();
    }

    // Részletes számlaadatok lekérdezése
    public HttpRequest keszitSzamlaOsszesitoKeres() {

        return HttpRequest.newBuilder()
                .uri(URI.create(
                        apiUrl + "/v3/accounts/" + accountId + "/summary"
                ))
                .header("Authorization", "Bearer " + apiToken)
                .header("Accept", "application/json")
                .GET()
                .build();
    }
}