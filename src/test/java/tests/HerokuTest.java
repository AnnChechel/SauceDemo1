package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class HerokuTest extends BaseTest {

    @Test(description = "Alert")
    public void openAlert() {
        herokuPage.openUrlHeroku("context_menu");
        herokuPage.clickToBox();
        Alert alert = driver.switchTo().alert();
        assertEquals(alert.getText(), "You selected a context menu");
        alert.accept();
        assertTrue(herokuPage.isEnabledBox());
    }

    @Test(description = "Drag and Drop")
    public void dragAndDrop() {
        herokuPage.openUrlHeroku("drag_and_drop");
        herokuPage.moveColumnsAToB();
        assertEquals(driver.findElement(By.cssSelector("#column-a > header")).getText(), "B");
        herokuPage.moveColumnsBToA();
        assertEquals(driver.findElement(By.cssSelector("#column-a > header")).getText(), "A");
    }

    @Test(description = "Frame")
    public void tryFrame() {
        herokuPage.openUrlHeroku("iframe");
        herokuPage.moveToFrame();
        assertEquals(herokuPage.getTextFromFrame(), "Your content goes here.");
        driver.switchTo().defaultContent();
    }
}
