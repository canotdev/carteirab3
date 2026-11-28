package br.com.canotdev.carteirab3.asset;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    Optional<Asset> findByMarketAndTicker(Market market, String ticker);
}
