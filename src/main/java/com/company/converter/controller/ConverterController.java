package com.company.converter.controller;

import com.company.converter.config.RateProperties;
import com.company.converter.dto.ConversionRequest;
import com.company.converter.dto.ConversionResponse;
import com.company.converter.service.ConverterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@Validated
@RequestMapping("/api")
@RequiredArgsConstructor
public class ConverterController {

    private final ConverterService converterService;

    @Value("${APP_NAME:Unknown Application}")
    private String applicationName;

    @Value("${app.message:Running in Default}")
    private String appMessage;

    @GetMapping("/converter")
    public ConversionResponse convert(@Valid ConversionRequest request) {
        log.info("Received conversion request: amount={}, from={}, to={}", 
                request.getAmount(), request.getFrom(), request.getTo());
        return converterService.convert(request);
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        log.info("Received request for application info. Application name: {}", applicationName);
        return Map.of("applicationName", applicationName);
    }

    @GetMapping("/profile")
    public Map<String, String> profile() {
        log.info("Received request for profile info. Message: {}", appMessage);
        return Map.of("message", appMessage);
    }

    @GetMapping("/rates")
    public List<RateProperties.RateConfig> rates() {
        log.info("Received request for all active conversion rates");
        return converterService.getRates();
    }
}
