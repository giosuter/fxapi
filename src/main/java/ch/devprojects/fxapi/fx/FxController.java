package ch.devprojects.fxapi.fx;

import java.math.BigDecimal;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping(path = "/api/rates", produces = MediaType.APPLICATION_JSON_VALUE)
public class FxController {

    private final FxService service;

    public FxController(FxService service) {
        this.service = service;
    }

    @GetMapping("/latest")
    public LatestResponse latest(
            @RequestParam("base")
            @Pattern(regexp = "^[A-Z]{3}$", message = "base must be a 3-letter currency code")
            String base) {
        return service.latest(base);
    }

    @GetMapping("/convert")
    public ConvertResponse convert(
            @RequestParam("from")
            @Pattern(regexp = "^[A-Z]{3}$", message = "from must be a 3-letter currency code")
            String from,
            @RequestParam("to")
            @Pattern(regexp = "^[A-Z]{3}$", message = "to must be a 3-letter currency code")
            String to,
            @RequestParam("amount") @Positive BigDecimal amount) {
        return service.convert(from, to, amount);
    }
}