import factory.WebDriverFactory;
import io.qameta.allure.*;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.RegisterPage;
import pages.LoginPage;
import pages.MainPage;
import utils.BrowserUtils;
import methods.UserMethods;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
@Epic("Stellar Burgers")
@Feature("Регистрация")
public class RegisterPageTest {
    private WebDriver driver;
    private RegisterPage registerPage;
    private String accessToken;
    private LoginPage loginPage;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        driver = WebDriverFactory.createDriver();
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        registerPage.open();
        driver.manage().window().maximize();
    }

    public static Stream<Arguments> getValidUserData() {
        return Stream.of(
                Arguments.of("Анна-Мария", "test4556@mail.com", "123456"),
                Arguments.of("Ivan", "test3478@yandex.ru", "password123")
        );
    }

    public static Stream<Arguments> getInvalidPasswordData() {
        return Stream.of(
                Arguments.of("Anna Smirnova", "test3@gmail.com", "abc"),
                Arguments.of("Олеся", "test4@mail.ru", "1")
        );
    }

    @ParameterizedTest(name = "Успешная регистрация")
    @MethodSource("getValidUserData")
    @DisplayName("Успешная регистрация с корректными данными")
    @Description("Проверяет несколько наборов корректных данных для регистрации")
    void registerSuccessful(String name, String email, String password) {

        registerPage.fullRegistrationForm(name, email, password);
        registerPage.clickRegister();

        String errorText = registerPage.getPasswordErrorText();
        assertTrue(errorText.isEmpty(), String.format("Ошибка пароля не должна появляться для: %s, %s", name, email));

        loginPage.open();
        loginPage.login(email, password);
        mainPage.waitUntilLoggedIn();

        accessToken = BrowserUtils.waitForAccessToken(driver, Duration.ofSeconds(20));
        System.out.println("TOKEN из localStorage: " + accessToken);
    }

    @ParameterizedTest(name = "Неуспешная регистрация")
    @MethodSource("getInvalidPasswordData")
    @DisplayName("Неуспешная регистрация с коротким паролем")
    @Description("Регистрация с коротким паролем должна быть неуспешна, должна отобразиться ошибка 'Некорректный пароль'")
    void registerInvalidPassword(String name, String email, String password) {
        registerPage.fullRegistrationForm(name, email, password);
        registerPage.clickRegister();

        String errorText = registerPage.getPasswordErrorText();
        assertEquals("Некорректный пароль", errorText,
                String.format("Должна быть ошибка для пароля '%s'", password));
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
