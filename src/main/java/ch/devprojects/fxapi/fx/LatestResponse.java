package ch.devprojects.fxapi.fx;

import java.math.BigDecimal;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonProperty;

public class LatestResponse {
    private String base;

    @JsonProperty("conversion_rates")
    private Map<String, BigDecimal> conversionRates;

    public LatestResponse() {}

    public LatestResponse(String base, Map<String, BigDecimal> conversionRates) {
        this.base = base;
        this.conversionRates = conversionRates;
    }

    public String getBase() {
        return base;
    }

    public Map<String, BigDecimal> getConversionRates() {
        return conversionRates;
    }
}