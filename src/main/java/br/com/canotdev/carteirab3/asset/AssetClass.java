package br.com.canotdev.carteirab3.asset;

public enum AssetClass {

    VARIABLE_INCOME("Renda variável"),
    FIXED_INCOME("Renda fixa");

    private final String displayName;

    AssetClass(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
