package tr.edu.subu.bil002.pages;

import org.openqa.selenium.WebDriver;

public class InventoryPage extends Page {
    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        visible(test("inventory-list"));
        return visible(test("title")).getText();
    }

    public void addBackpack() {
        click("add-to-cart-sauce-labs-backpack");
        visible(test("shopping-cart-badge"));
    }

    public String itemCount() {
        return visible(test("shopping-cart-badge")).getText();
    }

    public void openCart() {
        click("shopping-cart-link");
    }
}
