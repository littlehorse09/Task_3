package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import constants.Constants;

public class RegisterPage {

    private WebDriver driver;

    private By nameField = By.xpath(".//label[text()='Имя']/../input");
    private By emailField = By.xpath(".//label[text()='Email']/../input");
    private By passwordField = By.xpath(".//label[text()='Пароль']/../input");
    private By registerButton = By.xpath("//button[contains(text(),'Зарегистрироваться')]");
    private By passwordError = By.xpath(".//p[text()='Некорректный пароль']");
    private By loginButton = By.xpath(".//a[text()='Войти']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(Constants.REGISTER_URL);
    }

    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void fullRegistrationForm(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
    }

    public void clickRegister() {
        driver.findElement(registerButton).click();
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getPasswordErrorText() {
        if (!driver.findElements(passwordError).isEmpty()) {
            return driver.findElement(passwordError).getText();
        }
        return "";
    }
}