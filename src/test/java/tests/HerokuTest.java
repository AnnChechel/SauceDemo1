package tests;

import org.openqa.selenium.Alert;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class HerokuTest extends BaseTest {

    @Test(description = "Alert", enabled = false)
    public void openAlert() {
        herokuPage.openUrlHeroku("context_menu");
        herokuPage.clickToBox();
        Alert alert = driver.switchTo().alert();
        assertEquals(alert.getText(), "You selected a context menu");
        alert.accept();
        assertTrue(herokuPage.isEnabledBox());
    }

    @Test(description = "Drag and Drop", enabled = false)
    public void dragAndDrop() {
        herokuPage.openUrlHeroku("drag_and_drop");
        herokuPage.moveColumnsAToB();
        assertEquals(herokuPage.getHeaderColumnA(), "B");
        herokuPage.moveColumnsBToA();
        assertEquals(herokuPage.getHeaderColumnA(), "A");
    }

    @Test(description = "Frame", enabled = false)
    public void tryFrame() {
        herokuPage.openUrlHeroku("iframe");
        herokuPage.moveToFrame();
        assertEquals(herokuPage.getTextFromFrame(), "Your content goes here.");
        driver.switchTo().defaultContent();
    }
}
