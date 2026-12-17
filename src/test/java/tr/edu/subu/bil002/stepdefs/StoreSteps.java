package tr.edu.subu.bil002.stepdefs;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import tr.edu.subu.bil002.pages.*;

public class StoreSteps {
    private WebDriver driver;
    private LoginPage login;
    private InventoryPage inventory;
    private CartPage cart;
    private CheckoutPage order;

    @Before
    public void start() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,900", "--lang=en-US", "--disable-search-engine-choice-screen");
        options.setExperimentalOption("prefs", Map.of("credentials_enable_service", false,
                "profile.password_manager_enabled", false, "profile.password_manager_leak_detection", false));
        if (Boolean.getBoolean("headless")) options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        login = new LoginPage(driver);
        inventory = new InventoryPage(driver);
        cart = new CartPage(driver);
        order = new CheckoutPage(driver);
    }

    @After
    public void close(Scenario scenario) {
        if (driver == null) return;
        try {
            if (scenario.isFailed()) {
                byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(image, "image/png", "Hata anı");
            }
        } finally {
            driver.quit();
        }
    }

    @Given("giriş sayfasını açarım")
    public void open() { login.open(); }

    @When("{string} ve {string} ile giriş yaparım")
    public void login(String user, String password) { login.login(user, password); }

    @Then("ürün kataloğunu görürüm")
    public void products() { assertEquals("Products", inventory.title()); }

    @Then("giriş uyarısı {string} içerir")
    public void warning(String expected) {
        String message = login.error();
        assertTrue(message.contains(expected), message);
    }

    @Given("standart kullanıcı olarak giriş yaptım")
    public void loggedIn() {
        open();
        login("standard_user", "secret_sauce");
        products();
    }

    @When("sırt çantasını sepete eklerim")
    public void add() { inventory.addBackpack(); }

    @Then("sepet sayacı bir ürün gösterir")
    public void badge() { assertEquals("1", inventory.itemCount()); }

    @When("sepeti açarım")
    public void openCart() { inventory.openCart(); }

    @Then("sepette sırt çantasını görürüm")
    public void checkCart() { assertEquals("Sauce Labs Backpack", cart.product()); }

    @When("sırt çantasını sepetten çıkarırım")
    public void remove() { cart.removeBackpack(); }

    @Then("sepet boş görünür")
    public void empty() { assertTrue(cart.empty()); }

    @Given("sırt çantası için teslimat formunu açtım")
    public void shipping() {
        loggedIn();
        add();
        openCart();
        checkCart();
        cart.checkout();
    }

    @When("teslimat bilgilerini {string} posta koduyla gönderirim")
    public void fill(String postalCode) { order.fill(postalCode); }

    @When("teslimat formundan vazgeçerim")
    public void cancel() { order.cancelForm(); }

    @When("siparişi onaylarım")
    public void finish() { order.finish(); }

    @Then("sipariş onayını görürüm")
    public void confirmation() { assertEquals("Thank you for your order!", order.confirmation()); }

    @Then("posta kodu uyarısını görürüm")
    public void postalError() { assertTrue(order.error().contains("Postal Code is required")); }
}
