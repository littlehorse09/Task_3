import factory.WebDriverFactory;
import io.qameta.allure.*;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.*;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(AllureJunit5.class)
@Epic("Stellar Burgers")
@Feature("Переходы")
public class ConstructorTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        driver = WebDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        driver.manage().window().maximize();
        mainPage.open();
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    void bunSectionActive() {
        mainPage.clickSauceButton();
        mainPage.clickBunButton();
        mainPage.waitBunActive();
        assertTrue(mainPage.isBunActive(), "Раздел «Булки» должен быть активен");
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    void sauceSectionActive() {
        mainPage.clickFillingButton();
        mainPage.clickSauceButton();
        mainPage.waitSauceActive();
        assertTrue(mainPage.isSauceActive(), "Раздел «Соусы» должен быть активен");
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    void fillingSectionActive() {
        mainPage.clickSauceButton();
        mainPage.clickFillingButton();
        mainPage.waitFillingActive();
        assertTrue(mainPage.isFillingActive(), "Раздел «Начинки» должен быть активен");
    }

    @AfterEach
    public void teardown() {
        driver.quit();
    }
}
