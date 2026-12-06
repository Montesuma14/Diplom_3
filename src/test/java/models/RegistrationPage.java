package models;

import io.qameta.allure.Step;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.User;

public class RegistrationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By registrationButton = By.xpath("//form//button[text()='Зарегистрироваться']");
    private final By passwordError = By.cssSelector("p.input__error");
    private final By loginLink = By.cssSelector("a[href='/login']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Заполнить имя")
    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
    }

    @Step("Заполнить email")
    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step("Заполнить пароль")
    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Нажать кнопку регистрации")
    public void clickRegistrationButton() {
        wait.until(ExpectedConditions.elementToBeClickable(registrationButton)).click();
    }

    @Step("Перейти к входу со страницы регистрации")
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    @Step("Зарегистрировать пользователя")
    public void register(User user) {
        enterName(user.getName());
        enterEmail(user.getEmail());
        enterPassword(user.getPassword());
        clickRegistrationButton();
    }

    @Step("Получить текст ошибки пароля")
    public String getPasswordErrorText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).getText();
    }
}
