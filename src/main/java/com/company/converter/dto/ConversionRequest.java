package com.company.converter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConversionRequest {

    @NotNull(message = "Amount must be greater than zero")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than zero")
    @JsonProperty("amount")
    private BigDecimal amount;

    @NotBlank(message = "From currency cannot be empty")
    @JsonProperty("from")
    private String from;

    @NotBlank(message = "To currency cannot be empty")
    @JsonProperty("to")
    private String to;
}
