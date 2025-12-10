package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import constants.Constants;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    private By profileButton = By.xpath("//p[text()='Личный Кабинет']");
    private By orderButton = By.xpath(".//button[text()='Оформить заказ']");
    private By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(Constants.MAIN_URL);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void clickProfile() {
        driver.findElement(profileButton).click();
    }

    public void waitUntilLoggedIn() {
        new WebDriverWait(driver, Duration.ofSeconds(40))
                .until(ExpectedConditions.visibilityOfElementLocated(orderButton));
        System.out.println("Логин успешен, кнопка 'Оформить заказ' появилась");
    }

    public boolean isOrderButtonVisible() {
        try {
            return driver.findElement(orderButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

}
