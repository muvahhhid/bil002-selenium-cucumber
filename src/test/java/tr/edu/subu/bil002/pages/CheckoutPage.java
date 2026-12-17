package tr.edu.subu.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends Page {
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fill(String postalCode) {
        visible(By.id("first-name")).sendKeys("Demo");
        visible(By.id("last-name")).sendKeys("Test");
        if (!postalCode.isEmpty()) visible(By.id("postal-code")).sendKeys(postalCode);
        click("continue");
    }

    public void cancelForm() {
        click("cancel");
    }

    public void finish() {
        click("finish");
    }

    public String confirmation() {
        return visible(test("complete-header")).getText();
    }
}
