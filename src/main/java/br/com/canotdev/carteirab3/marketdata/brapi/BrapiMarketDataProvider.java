package br.com.canotdev.carteirab3.marketdata.brapi;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BrapiMarketDataProvider {

    private static final int PAGE_SIZE = 2000;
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
}
