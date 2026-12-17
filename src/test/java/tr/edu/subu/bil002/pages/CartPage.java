package tr.edu.subu.bil002.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends Page {
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String product() {
        visible(test("cart-list"));
        return visible(test("inventory-item-name")).getText();
    }

    public void removeBackpack() {
        click("remove-sauce-labs-backpack");
    }

    public boolean empty() {
        visible(test("cart-list"));
        return wait.until(ExpectedConditions.numberOfElementsToBe(test("inventory-item"), 0)).isEmpty();
    }

    public void checkout() {
        click("checkout");
    }
}
