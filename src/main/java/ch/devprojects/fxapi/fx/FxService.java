package ch.devprojects.fxapi.fx;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FxService {

    private final RestClient http;
    private final String apiBase;
    private final String apiKey;

    public FxService(
            RestClient.Builder builder,
            @Value("${fx.api.base}") String apiBase,
            @Value("${fx.api.key}") String apiKey) {
        this.http = builder.build();
        this.apiBase = apiBase.endsWith("/") ? apiBase.substring(0, apiBase.length() - 1) : apiBase;
        this.apiKey = apiKey;
    }

    public LatestResponse latest(String base) {
        String b = base.toUpperCase(Locale.ROOT);
        String url = String.format("%s/%s/latest/%s", apiBase, apiKey, b);
        LatestResponse resp = http.get().uri(url).retrieve().body(LatestResponse.class);
        if (resp == null || resp.getConversionRates() == null || resp.getConversionRates().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Upstream FX provider returned empty rates");
        }
        return resp;
    }

    public ConvertResponse convert(String from, String to, BigDecimal amount) {
        LatestResponse latest = latest(from);
        Map<String, BigDecimal> rates = latest.getConversionRates();

        BigDecimal rate = rates.get(to.toUpperCase(Locale.ROOT));
        if (rate == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Unsupported currency pair: " + from + "→" + to);
        }

        BigDecimal converted = amount.multiply(rate).setScale(3, RoundingMode.HALF_UP);
        BigDecimal rateRounded = rate.setScale(6, RoundingMode.HALF_UP); // keep more precision for the rate
        return new ConvertResponse(from.toUpperCase(Locale.ROOT), to.toUpperCase(Locale.ROOT), rateRounded, converted);
    }
}