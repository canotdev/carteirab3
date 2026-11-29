package br.com.canotdev.carteirab3.marketdata.brapi;

public record BrapiTicker(String symbol, String name, String subType, String logoUrl, String sector, String subsector, boolean isActive) {}