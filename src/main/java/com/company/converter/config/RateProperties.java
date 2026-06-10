package com.company.converter.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;

@Data
@Validated
@ConfigurationProperties(prefix = "app")
public class RateProperties {

    @Valid
    @NotNull
    private List<RateConfig> rates;

    @Data
    public static class RateConfig {
        @NotBlank
        private String from;

        @NotBlank
        private String to;

        @NotNull
        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal rate;
    }

    public BigDecimal getRate(String from, String to) {
        if (rates == null) {
            return null;
        }
        return rates.stream()
                .filter(r -> r.getFrom().equalsIgnoreCase(from) && r.getTo().equalsIgnoreCase(to))
                .map(RateConfig::getRate)
                .findFirst()
                .orElse(null);
    }
}
