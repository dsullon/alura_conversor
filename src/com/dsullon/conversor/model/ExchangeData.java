package com.dsullon.conversor.model;

public record ExchangeData(
        String base_code,
        String target_code,
        Double conversion_rate,
        Double conversion_result) {
}
