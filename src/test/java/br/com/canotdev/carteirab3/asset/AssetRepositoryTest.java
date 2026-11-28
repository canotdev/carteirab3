package br.com.canotdev.carteirab3.asset;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AssetRepositoryTest {

    // Ticker fictício: os testes usam o mesmo banco do desenvolvimento, que terá ativos reais
    private static final String TICKER = "XTEST3";

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void shouldFindAssetByMarketAndTicker() {
        assetRepository.save(newAsset(TICKER));
        entityManager.flush();
        entityManager.clear();

        Optional<Asset> found = assetRepository.findByMarketAndTicker(Market.B3, TICKER);

        assertThat(found).isPresent();
        Asset asset = found.get();
        assertThat(asset.getId()).isNotNull();
        assertThat(asset.getName()).isEqualTo("Ativo de Teste S.A.");
        assertThat(asset.getType()).isEqualTo(AssetType.STOCK);
        assertThat(asset.isActive()).isTrue();
        assertThat(asset.getCreatedAt()).isNotNull();
        assertThat(asset.getUpdatedAt()).isNotNull();
    }

    @Test
    void shouldReturnEmptyWhenTickerDoesNotExist() {
        Optional<Asset> found = assetRepository.findByMarketAndTicker(Market.B3, "XNONE3");

        assertThat(found).isEmpty();
    }

    @Test
    void shouldRejectDuplicateTickerInSameMarket() {
        assetRepository.saveAndFlush(newAsset(TICKER));

        assertThatThrownBy(() -> assetRepository.saveAndFlush(newAsset(TICKER)))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    private static Asset newAsset(String ticker) {
        return new Asset(ticker, "Ativo de Teste S.A.", AssetType.STOCK, Market.B3,
                "Finance", "Banks", null);
    }
}
