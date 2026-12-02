package br.com.canotdev.carteirab3.marketdata.brapi;

import br.com.canotdev.carteirab3.asset.AssetType;
import br.com.canotdev.carteirab3.asset.Market;
import br.com.canotdev.carteirab3.marketdata.MarketTicker;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.restclient.test.autoconfigure.RestClientTest;
import org.springframework.context.annotation.Import;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.ExpectedCount;
import org.springframework.test.web.client.MockRestServiceServer;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@RestClientTest(BrapiMarketDataProvider.class)
@Import(BrapiClientConfig.class)
class BrapiMarketDataProviderTest {

    @Autowired
    private BrapiMarketDataProvider provider;

    // A "brapi falsa": intercepta os pedidos do RestClient e responde o que definirmos
    @Autowired
    private MockRestServiceServer server;

    @Value("classpath:brapi/tickers-page-1.json")
    private Resource page1Json;

    @Value("classpath:brapi/tickers-page-2.json")
    private Resource page2Json;

    @Value("classpath:brapi/tickers-mixed-types.json")
    private Resource mixedTypesJson;

    @Test
    void shouldRequestPageAndMapResponseToRecords() {
        server.expect(requestTo("https://brapi.dev/api/v2/tickers?page=1&limit=2000"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(page1Json, MediaType.APPLICATION_JSON));

        BrapiTickerResponse response = provider.fetchPage(1);

        server.verify();
        assertThat(response.results()).hasSize(2);

        BrapiTicker stock = response.results().get(0);
        assertThat(stock.symbol()).isEqualTo("BBAS3");
        assertThat(stock.name()).isEqualTo("BCO BRASIL S.A.");
        assertThat(stock.subType()).isEqualTo("stock");
        assertThat(stock.sector()).isEqualTo("Finance");
        assertThat(stock.subsector()).isEqualTo("Bancos Diversificados");
        assertThat(stock.logoUrl()).isEqualTo("https://icons.brapi.dev/icons/BBAS3.svg");
        assertThat(stock.isActive()).isTrue();

        BrapiTicker etf = response.results().get(1);
        assertThat(etf.symbol()).isEqualTo("FNAM11");
        assertThat(etf.subType()).isEqualTo("etf");
        assertThat(etf.sector()).isNull();

        assertThat(response.pagination().hasNextPage()).isTrue();
    }

    @Test
    void shouldFetchAllPagesUntilThereIsNoNextPage() {
        server.expect(requestTo("https://brapi.dev/api/v2/tickers?page=1&limit=2000"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(page1Json, MediaType.APPLICATION_JSON));

        server.expect(requestTo("https://brapi.dev/api/v2/tickers?page=2&limit=2000"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(page2Json, MediaType.APPLICATION_JSON));

        List<BrapiTicker> tickers = provider.fetchAll();

        server.verify();
        assertThat(tickers).hasSize(3);

        assertThat(tickers).extracting(BrapiTicker::symbol).containsExactly("BBAS3", "FNAM11", "HGLG11");
    }

    @Test
    void shouldStopWhenMaxPagesIsReached() {
        server.expect(ExpectedCount.times(10), method(HttpMethod.GET))
                .andRespond(withSuccess(page1Json, MediaType.APPLICATION_JSON));

        assertThatThrownBy(() -> provider.fetchAll())
                .isInstanceOf(IllegalStateException.class);

        server.verify();
    }

    @Test
    void shouldConvertTickersAndSkipTypesOutsideCatalog() {
        server.expect(requestTo("https://brapi.dev/api/v2/tickers?page=1&limit=2000"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(mixedTypesJson, MediaType.APPLICATION_JSON));

        List<MarketTicker> tickers = provider.fetchTickers();

        server.verify();

        assertThat(tickers).hasSize(1);

        MarketTicker stock = tickers.get(0);
        assertThat(stock.ticker()).isEqualTo("BBAS3");
        assertThat(stock.type()).isEqualTo(AssetType.STOCK);
        assertThat(stock.market()).isEqualTo(Market.B3);
        assertThat(stock.sector()).isEqualTo("Finance");
        assertThat(stock.subsector()).isEqualTo("Bancos Diversificados");
        assertThat(stock.logoUrl()).isEqualTo("https://icons.brapi.dev/icons/BBAS3.svg");
    }

}
