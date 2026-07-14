package enums;

public enum Goods {
    T_SHIRT("Sauce Labs Bolt T-Shirt"),
    BACKPACK("Sauce Labs Backpack"),
    BIKE_LIGHT("Sauce Labs Bike Light"),
    FLEECE_JACKET("Sauce Labs Fleece Jacket"),
    ONESIE("Sauce Labs Onesie");

    private final String good;

    Goods(String good) {
        this.good = good;
    }

    public String getGood() {
        return good;
    }
}
