package utils;

public class Urls {
    public static final String BASE_URL = PropertyReader.getProperty("saucedemo.url");
    private static final String ENDPOINT_INVENTORY = "inventory.html";
    public static final String URL_INVENTORY = BASE_URL + ENDPOINT_INVENTORY;
    private static final String ENDPOINT_CART = "cart.html";
    public static final String URL_CART = BASE_URL + ENDPOINT_CART;
    private static final String ENDPOINT_CHECKOUT_ONE = "checkout-step-one.html";
    public static final String URL_CHECKOUT_ONE = BASE_URL + ENDPOINT_CHECKOUT_ONE;
    private static final String ENDPOINT_CHECKOUT_TWO = "checkout-step-two.html";
    public static final String URL_CHECKOUT_TWO = BASE_URL + ENDPOINT_CHECKOUT_TWO;
    private static final String ENDPOINT_FINISH = "checkout-complete.html";
    public static final String URL_FINISH = BASE_URL + ENDPOINT_FINISH;
}
