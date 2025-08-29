package ch.devprojects.fxapi.fx;

import java.math.BigDecimal;

public class ConvertResponse {
    private String from;
    private String to;
    private BigDecimal rate;
    private BigDecimal converted;

    public ConvertResponse() {}

    public ConvertResponse(String from, String to, BigDecimal rate, BigDecimal converted) {
        this.from = from;
        this.to = to;
        this.rate = rate;
        this.converted = converted;
    }

    public String getFrom() { return from; }
    public String getTo() { return to; }
    public BigDecimal getRate() { return rate; }
    public BigDecimal getConverted() { return converted; }
}