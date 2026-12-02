package br.com.canotdev.carteirab3.marketdata.brapi;

import br.com.canotdev.carteirab3.asset.AssetType;
import br.com.canotdev.carteirab3.asset.Market;
import br.com.canotdev.carteirab3.marketdata.MarketDataProvider;
import br.com.canotdev.carteirab3.marketdata.MarketTicker;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Component
public class BrapiMarketDataProvider implements MarketDataProvider {

    private static final int PAGE_SIZE = 2000;
    private static final int MAX_PAGES = 10;
    private final RestClient restClient;

    public BrapiMarketDataProvider(RestClient restClient) {
        this.restClient = restClient;
    }

    BrapiTickerResponse fetchPage(int page) {
        return restClient.get()
                .uri("/api/v2/tickers?page={page}&limit={limit}", page, PAGE_SIZE)
                .retrieve()
                .body(BrapiTickerResponse.class);
    }

    List<BrapiTicker> fetchAll() {
        List<BrapiTicker> tickers = new ArrayList<>();
        int page = 1;
        BrapiTickerResponse response;

        do {
            if (page > MAX_PAGES) {
                throw new IllegalStateException("O limite de páginas foi atingido.");
            }
            response = fetchPage(page);
            tickers.addAll(response.results());
            page++;
        }
        while (response.pagination().hasNextPage());

        return tickers;
    }

    @Override
    public List<MarketTicker> fetchTickers() {
        List<MarketTicker> result = new ArrayList<>();

        for (BrapiTicker ticker : fetchAll()) {
            AssetType type = toAssetType(ticker.subType());
            if (type == null) {
                continue;
            }
            result.add(new MarketTicker(ticker.symbol(), ticker.name(), type, Market.B3, ticker.sector(), ticker.subsector(), ticker.logoUrl()));
        }
        return result;
    }

    private AssetType toAssetType(String subType) {
        if (subType == null || subType.isEmpty()) {
            return null;
        }
        return switch (subType) {
            case "stock" -> AssetType.STOCK;
            case "unit" -> AssetType.UNIT;
            case "fii" -> AssetType.FII;
            case "fi-agro" -> AssetType.FI_AGRO;
            case "fi-infra" -> AssetType.FI_INFRA;
            case "etf" -> AssetType.ETF;
            case "bdr" -> AssetType.BDR;
            default -> null;
        };
    }
}
