package br.com.canotdev.carteirab3.marketdata;

import br.com.canotdev.carteirab3.asset.AssetType;
import br.com.canotdev.carteirab3.asset.Market;

public record MarketTicker(String ticker, String name, AssetType type, Market market, String sector, String subsector,
                           String logoUrl) {
}
