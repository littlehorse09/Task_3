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
import pages.ForgotPasswordPage;
import constants.Constants;
import utils.BrowserUtils;
import methods.UserMethods;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;


@ExtendWith(AllureJunit5.class)
@Epic("Stellar Burgers")
@Feature("Авторизация")
public class LoginPageTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private MainPage mainPage;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;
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
        forgotPasswordPage = new ForgotPasswordPage(driver);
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
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    void loginMainPageSuccessful() {
        mainPage.open();
        mainPage.clickLogin();
        loginPage.login(email, password);
        mainPage.waitUntilLoggedIn();
        accessToken = BrowserUtils.waitForAccessToken(driver, Duration.ofSeconds(20));
        assertTrue(mainPage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' должна быть видна после логина");
        assertEquals(Constants.MAIN_URL, mainPage.getCurrentUrl(), "После логина должен быть на главной");
    }

    @Test
    @DisplayName("Вход по кнопке «Личный кабинет» на главной")
    void loginPersonalAccountMainPageSuccessful() {
        mainPage.open();
        mainPage.clickProfile();
        loginPage.login(email, password);
        mainPage.waitUntilLoggedIn();
        accessToken = BrowserUtils.waitForAccessToken(driver, Duration.ofSeconds(20));
        assertTrue(mainPage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' должна быть видна после логина");
        assertEquals(Constants.MAIN_URL, mainPage.getCurrentUrl(), "После логина должен быть на главной");
    }

    @Test
    @DisplayName("Вход через кнопку «Войти» на форме регистрации")
    void loginButtonRegisterForm() {
        registerPage.open();
        registerPage.clickLogin();
        loginPage.login(email, password);
        mainPage.waitUntilLoggedIn();
        accessToken = BrowserUtils.waitForAccessToken(driver, Duration.ofSeconds(20));
        assertTrue(mainPage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' должна быть видна после логина");
        assertEquals(Constants.MAIN_URL, mainPage.getCurrentUrl(), "После логина должен быть на главной");
    }

    @Test
    @DisplayName("Вход через кнопку «Войти» на форме восстановления пароля")
    void loginButtonForgotPasswordForm() {
        forgotPasswordPage.open();
        forgotPasswordPage.clickLogin();
        loginPage.login(email, password);
        mainPage.waitUntilLoggedIn();
        accessToken = BrowserUtils.waitForAccessToken(driver, Duration.ofSeconds(20));
        assertTrue(mainPage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' должна быть видна после логина");
        assertEquals(Constants.MAIN_URL, mainPage.getCurrentUrl(), "После логина должен быть на главной");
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
