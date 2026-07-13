package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationPanel {
    private final WebDriver driver;
    private final By basketLink = By.cssSelector(".shopping_cart_link");
    private final By burgerMenu = By.id("react-burger-menu-btn");

    public NavigationPanel(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToBasket() {
        driver.findElement(basketLink).click();
    }

    public void openBurgerMenu() {
        driver.findElement(burgerMenu).click();
    }
}
