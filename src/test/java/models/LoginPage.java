package models;

import io.qameta.allure.Step;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.User;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By registrationLink = By.cssSelector("a[href='/register']");
    private final By loginHeading = By.xpath("//main//h2[text()='Вход']");
    private final By loginButton = By.xpath("//form//button[text()='Войти']");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By forgotPasswordLink = By.cssSelector("a[href='/forgot-password']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Перейти к регистрации")
    public void clickRegistrationLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registrationLink)).click();
    }

    @Step("Перейти к восстановлению пароля")
    public void clickForgotPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }

    @Step("Ввести email")
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    @Step("Нажать кнопку входа")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Войти в аккаунт")
    public void login(User user) {
        enterEmail(user.getEmail());
        enterPassword(user.getPassword());
        clickLoginButton();
    }

    @Step("Проверить отображение формы входа")
    public boolean isLoginFormDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeading));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
