package tr.edu.subu.bil002.pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

abstract class Page {
    protected final WebDriverWait wait;

    Page(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    protected By test(String name) {
        return By.cssSelector("[data-test='" + name + "']");
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(test(name))).click();
    }

    public String error() {
        return visible(test("error")).getText();
    }
}
