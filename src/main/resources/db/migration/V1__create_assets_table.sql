CREATE TABLE assets (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ticker     VARCHAR(20)  NOT NULL,
    name       VARCHAR(255) NOT NULL,
    type       VARCHAR(20)  NOT NULL,
    market     VARCHAR(10)  NOT NULL,
    sector     VARCHAR(100),
    subsector  VARCHAR(100),
    logo_url   VARCHAR(500),
    active     BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ  NOT NULL,
    updated_at TIMESTAMPTZ  NOT NULL,

    CONSTRAINT uk_assets_market_ticker UNIQUE (market, ticker),
    CONSTRAINT ck_assets_type CHECK (type IN ('STOCK', 'UNIT', 'FII', 'FI_AGRO', 'FI_INFRA', 'ETF', 'BDR')),
    CONSTRAINT ck_assets_market CHECK (market IN ('B3'))
);
