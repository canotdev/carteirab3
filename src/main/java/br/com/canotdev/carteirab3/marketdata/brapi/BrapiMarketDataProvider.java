package br.com.canotdev.carteirab3.marketdata.brapi;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Component
public class BrapiMarketDataProvider {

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
}