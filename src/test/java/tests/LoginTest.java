package tests;

import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.withAdminPermission;
import static utils.Urls.URL_INVENTORY;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.User;
import user.UserFactory;

public class LoginTest extends BaseTest {
    @Test
    public void checkLogin() {
        loginPage
                .openUrl()
                .login(withAdminPermission());

        assertEquals(productsPage.getUrlPage(), URL_INVENTORY);
        assertEquals(productsPage.getTitle(), PRODUCTS.getDisplayName(), "Заголовок страницы не соответствует");
    }

    @DataProvider(name = "incorrectLoginAndPasswordData")
    public Object[][] loginData() {
        return new Object[][]{
                {UserFactory.withEmptyLoginPermission(), "Epic sadface: Username is required"},
                {UserFactory.withEmptyPasswordPermission(),"Epic sadface: Password is required"},
                {UserFactory.withLockedPermission(), "Epic sadface: Sorry, this user has been locked out."},
                {UserFactory.withInvalidLoginPermission(), "Epic sadface: Username and password do not match any user in this service"}
        };
    }

    @Test(dataProvider = "incorrectLoginAndPasswordData")
    public void checkIncorrectLoginAndPassword(User user, String message) {
        loginPage
                .openUrl()
                .login(user);
        assertTrue(loginPage.isErrorDisplayed(), "Текст ошибки невидим");
        assertEquals(loginPage.getErrorText(), message, "Текст ошибки не совпадает с шаблоном");
    }
 }
