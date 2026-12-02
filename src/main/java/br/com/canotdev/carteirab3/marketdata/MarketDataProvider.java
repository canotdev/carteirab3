package br.com.canotdev.carteirab3.marketdata;

import java.util.List;

public interface MarketDataProvider {

    List<MarketTicker> fetchTickers();
}
