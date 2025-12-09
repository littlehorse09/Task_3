package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BrowserUtils {

    public static String waitForAccessToken(WebDriver driver, Duration timeout) {
        WebDriverWait wait = new WebDriverWait(driver, timeout);
        return wait.until(d -> {
            Object token = ((JavascriptExecutor) d)
                    .executeScript("return window.localStorage.getItem(arguments[0]);",
                            "accessToken");
            if (token == null) {
                return null;
            }
            String value = token.toString();
            return value.isEmpty() ? null : value;
        });
    }
}
