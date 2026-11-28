package br.com.canotdev.carteirab3.asset;

public enum AssetCategory {

    STOCKS("Ações", AssetClass.VARIABLE_INCOME),
    FIIS_AND_FIAGROS("FIIs e Fiagros", AssetClass.VARIABLE_INCOME),
    FI_INFRA("FI-Infra", AssetClass.VARIABLE_INCOME),
    ETFS("ETFs", AssetClass.VARIABLE_INCOME),
    BDRS("BDRs", AssetClass.VARIABLE_INCOME),
    FIXED_INCOME("Renda fixa", AssetClass.FIXED_INCOME);

    private final String displayName;
    private final AssetClass assetClass;

    AssetCategory(String displayName, AssetClass assetClass) {
        this.displayName = displayName;
        this.assetClass = assetClass;
    }

    public String getDisplayName() {
        return displayName;
    }

    public AssetClass getAssetClass() {
        return assetClass;
    }
}
