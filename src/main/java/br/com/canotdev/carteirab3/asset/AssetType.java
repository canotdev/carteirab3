package br.com.canotdev.carteirab3.asset;

public enum AssetType {

    STOCK("Ação", AssetCategory.STOCKS),
    UNIT("Unit", AssetCategory.STOCKS),
    FII("FII", AssetCategory.FIIS_AND_FIAGROS),
    FI_AGRO("Fiagro", AssetCategory.FIIS_AND_FIAGROS),
    FI_INFRA("FI-Infra", AssetCategory.FI_INFRA),
    ETF("ETF", AssetCategory.ETFS),
    BDR("BDR", AssetCategory.BDRS);

    private final String displayName;
    private final AssetCategory category;

    AssetType(String displayName, AssetCategory category) {
        this.displayName = displayName;
        this.category = category;
    }

    public String getDisplayName() {
        return displayName;
    }

    public AssetCategory getCategory() {
        return category;
    }

    public AssetClass getAssetClass() {
        return category.getAssetClass();
    }
}
