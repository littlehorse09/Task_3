package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import constants.Constants;

public class ForgotPasswordPage {
    private WebDriver driver;

    private By loginButton = By.xpath(".//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(Constants.FORGOT_PASSWORD_URL);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}
