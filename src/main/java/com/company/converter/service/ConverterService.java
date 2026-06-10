package com.company.converter.service;

import com.company.converter.config.RateProperties;
import com.company.converter.converter.CurrencyConverter;
import com.company.converter.dto.ConversionRequest;
import com.company.converter.dto.ConversionResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConverterService {

    private final CurrencyConverter currencyConverter;
    private final RateProperties rateProperties;

    public ConversionResponse convert(ConversionRequest request) {
        String from = request.getFrom();
        String to = request.getTo();
        BigDecimal amount = request.getAmount();

        BigDecimal rate = rateProperties.getRate(from, to);
        if (rate == null) {
            log.warn("Conversion failed: Rate not configured from {} to {}", from, to);
            throw new IllegalArgumentException("Conversion rate from " + from + " to " + to + " is not configured");
        }

        BigDecimal result = currencyConverter.convert(amount, from, to);
        log.info("Successfully converted {} from {} to {}. Result: {}", amount, from, to, result);

        return ConversionResponse.builder()
                .amount(amount)
                .from(from)
                .to(to)
                .rate(rate)
                .result(result)
                .build();
    }

    public List<RateProperties.RateConfig> getRates() {
        List<RateProperties.RateConfig> rates = rateProperties.getRates();
        log.info("Fetched {} configured rate definitions", rates != null ? rates.size() : 0);
        return rates;
    }
}
