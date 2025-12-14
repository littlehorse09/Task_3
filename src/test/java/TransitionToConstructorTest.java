import factory.WebDriverFactory;
import io.qameta.allure.*;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.MainPage;
import pages.LoginPage;
import pages.RegisterPage;
import pages.ProfilePage;
import constants.Constants;
import utils.BrowserUtils;
import methods.UserMethods;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;


@ExtendWith(AllureJunit5.class)
@Epic("Stellar Burgers")
@Feature("Переходы")
public class TransitionToConstructorTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private MainPage mainPage;
    private RegisterPage registerPage;
    private ProfilePage profilePage;
    private String accessToken;
    private String name;
    private String email;
    private String password;

    @BeforeEach
    void setUp() {
        driver = WebDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        profilePage = new ProfilePage(driver);
        driver.manage().window().maximize();

        long timestamp = System.currentTimeMillis();
        name = "Olesya";
        email = "login_" + timestamp + "@mail.com";
        password = "password123";

        registerPage.open();
        registerPage.fullRegistrationForm(name, email, password);
        registerPage.clickRegister();
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    void transitionToConstructor() {
        loginPage.open();
        loginPage.login(email, password);
        mainPage.waitUntilLoggedIn();
        accessToken = BrowserUtils.waitForAccessToken(driver, Duration.ofSeconds(20));
        mainPage.clickProfile();
        profilePage.waitUntilLoggedIn();
        profilePage.clickConstructor();
        assertTrue(mainPage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' должна быть видна после перехода из личного кабинета в конструктор");
        assertEquals(Constants.MAIN_URL, mainPage.getCurrentUrl(), "После перехода из личного кабинета в конструктор должен быть на главной странице");
    }

    @Test
    @DisplayName("Переход из личного кабинета по лого")
    void transitionToLogo() {
        loginPage.open();
        loginPage.login(email, password);
        mainPage.waitUntilLoggedIn();
        accessToken = BrowserUtils.waitForAccessToken(driver, Duration.ofSeconds(20));
        mainPage.clickProfile();
        profilePage.waitUntilLoggedIn();
        profilePage.clickLogo();
        assertTrue(mainPage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' должна быть видна после перехода из личного кабинета в конструктор");
        assertEquals(Constants.MAIN_URL, mainPage.getCurrentUrl(), "После перехода из личного кабинета в конструктор должен быть на главной странице");
    }

    @AfterEach
    void deleteUser() {
        if (accessToken != null) {
            try {
                UserMethods.deleteUser(accessToken)
                        .then()
                        .statusCode(202);
            } catch (Exception e) {
                System.err.println("Не удалось удалить пользователя с токеном " + e.getMessage());
            }
        }
        driver.quit();
    }
}
