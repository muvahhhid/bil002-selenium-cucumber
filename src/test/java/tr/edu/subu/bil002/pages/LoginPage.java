package tr.edu.subu.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends Page {
    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void open() {
        driver.get("https://www.saucedemo.com/");
        visible(By.id("user-name"));
    }

    public void login(String user, String password) {
        if (!user.isEmpty()) visible(By.id("user-name")).sendKeys(user);
        if (!password.isEmpty()) visible(By.id("password")).sendKeys(password);
        click("login-button");
    }
}
