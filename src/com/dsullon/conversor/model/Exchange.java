package com.dsullon.conversor.model;

public class Exchange {
    private String baseCode;
    private String targetCode;
    private Double conversionRate;
    private Double conversionResult;

    public Exchange(ExchangeData exchangeData){
        baseCode = exchangeData.base_code();
        targetCode = exchangeData.target_code();
        conversionRate = exchangeData.conversion_rate();
        conversionResult = exchangeData.conversion_result();
    }

    public String getBaseCode() {
        return baseCode;
    }

    public void setBaseCode(String baseCode) {
        this.baseCode = baseCode;
    }

    public String getTargetCode() {
        return targetCode;
    }

    public void setTargetCode(String targetCode) {
        this.targetCode = targetCode;
    }

    public Double getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(Double conversionRate) {
        this.conversionRate = conversionRate;
    }

    public Double getConversionResult() {
        return conversionResult;
    }

    public void setConversionResult(Double conversionResult) {
        this.conversionResult = conversionResult;
    }

    @Override
    public String toString() {
        return "Tasa de conversión= " + conversionRate +
                ", Resultado= " + conversionResult +
                ", Moneda= " + baseCode + " - " + targetCode;
    }
}
