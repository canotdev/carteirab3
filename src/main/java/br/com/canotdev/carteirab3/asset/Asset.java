package br.com.canotdev.carteirab3.asset;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "assets")
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String ticker;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AssetType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Market market;

    @Column(length = 100)
    private String sector;

    @Column(length = 100)
    private String subsector;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Asset() {
        // exigido pelo JPA
    }

    public Asset(String ticker, String name, AssetType type, Market market,
                 String sector, String subsector, String logoUrl) {
        this.ticker = ticker;
        this.name = name;
        this.type = type;
        this.market = market;
        this.sector = sector;
        this.subsector = subsector;
        this.logoUrl = logoUrl;
        this.active = true;
    }

    public void updateFrom(String name, AssetType type, String sector, String subsector, String logoUrl) {
        this.name = name;
        this.type = type;
        this.sector = sector;
        this.subsector = subsector;
        this.logoUrl = logoUrl;
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getTicker() {
        return ticker;
    }

    public String getName() {
        return name;
    }

    public AssetType getType() {
        return type;
    }

    public Market getMarket() {
        return market;
    }

    public String getSector() {
        return sector;
    }

    public String getSubsector() {
        return subsector;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
