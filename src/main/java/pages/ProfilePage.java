package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private WebDriver driver;

    private By orderHistory = By.xpath("//a[.='История заказов']");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOrderHistoryVisible() {
        try {
            return driver.findElement(orderHistory).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void waitUntilLoggedIn() {
        new WebDriverWait(driver, Duration.ofSeconds(40))
                .until(ExpectedConditions.visibilityOfElementLocated(orderHistory));
        System.out.println("Вход в ЛК успешен, кнопка 'История заказов' появилась");
    }
}
