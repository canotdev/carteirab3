package br.com.canotdev.carteirab3.marketdata.brapi;

import java.util.List;

public record BrapiTickerResponse(List<BrapiTicker> results, BrapiPagination pagination) {}