
package hu.nje.javaeloadas.request;

import hu.nje.javaeloadas.config.ForexConfig;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpRequest;

@Component
public class OandaOrderRequest {

    private final String apiUrl = ForexConfig.API_URL;
    private final String apiToken = ForexConfig.API_TOKEN;
    private final String accountId = ForexConfig.ACCOUNT_ID;

    public HttpRequest keszitPiaciMegbizas(
            String devizapar,
            int units) {

        if (devizapar == null ||
                !devizapar.matches("[A-Z]{3}_[A-Z]{3}")) {

            throw new IllegalArgumentException(
                    "Érvénytelen devizapár."
            );
        }

        if (units == 0) {
            throw new IllegalArgumentException(
                    "A kereskedési egységek száma nem lehet nulla."
            );
        }

        String url = apiUrl
                + "/v3/accounts/"
                + accountId
                + "/orders";

        String jsonBody = """
                {
                    "order": {
                        "type": "MARKET",
                        "instrument": "%s",
                        "units": "%d",
                        "timeInForce": "FOK",
                        "positionFill": "DEFAULT"
                    }
                }
                """.formatted(devizapar, units);

        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiToken)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();
    }
}
