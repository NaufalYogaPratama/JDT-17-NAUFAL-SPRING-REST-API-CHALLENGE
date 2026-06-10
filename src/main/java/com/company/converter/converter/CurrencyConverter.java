package com.company.converter.converter;

import com.company.converter.config.RateProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class CurrencyConverter {

    private final RateProperties rateProperties;

    public BigDecimal convert(BigDecimal amount, String from, String to) {
        BigDecimal rate = rateProperties.getRate(from, to);
        if (rate == null) {
            log.error("Conversion rate lookup failed for: {} to {}", from, to);
            throw new IllegalArgumentException("Conversion rate from " + from + " to " + to + " is not configured");
        }
        BigDecimal result = amount.multiply(rate);
        log.debug("Converted amount {} {} to {} {} using rate {}", amount, from, result, to, rate);
        return result;
    }
}
