package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import constants.Constants;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    private By profileButton = By.xpath("//p[text()='Личный Кабинет']");
    private By orderButton = By.xpath(".//button[text()='Оформить заказ']");
    private By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private By bunButton = By.xpath("//span[@class='text text_type_main-default' and text()='Булки']");
    private By bunButtonActive = By.xpath("//div[contains(@class,'tab_tab_type_current')]/span[text()='Булки']");
    private By sauceButton = By.xpath("//span[@class='text text_type_main-default' and text()='Соусы']");
    private By sauceButtonActive = By.xpath("//div[contains(@class,'tab_tab_type_current')]/span[text()='Соусы']");
    private By fillingButton = By.xpath("//span[@class='text text_type_main-default' and text()='Начинки']");
    private By fillingButtonActive = By.xpath("//div[contains(@class,'tab_tab_type_current')]/span[text()='Начинки']");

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

    public void clickBunButton() {
        driver.findElement(bunButton).click();
    }

    public void clickSauceButton() {
        driver.findElement(sauceButton).click();
    }

    public void clickFillingButton() {
        WebElement tab = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(fillingButton));
        tab.click();
    }

    public void waitUntilLoggedIn() {
        new WebDriverWait(driver, Duration.ofSeconds(80))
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

    public void waitBunActive() {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(bunButtonActive));
    }

    public void waitSauceActive() {
        new WebDriverWait(driver, Duration.ofSeconds(40))
                .until(ExpectedConditions.visibilityOfElementLocated(sauceButtonActive));
    }

    public void waitFillingActive() {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(fillingButtonActive));
    }

    public boolean isBunActive() {
        return !driver.findElements(bunButtonActive).isEmpty();
    }

    public boolean isSauceActive() {
        return !driver.findElements(sauceButtonActive).isEmpty();
    }

    public boolean isFillingActive() {
        return !driver.findElements(fillingButtonActive).isEmpty();
    }
}
