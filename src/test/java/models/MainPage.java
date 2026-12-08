package models;

import io.qameta.allure.Step;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalAccountLink = By.cssSelector("a[href='/account']");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");
    private final By bunsTab = By.xpath("//div[span[text()='Булки']]");
    private final By saucesTab = By.xpath("//div[span[text()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[span[text()='Начинки']]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Нажать кнопку \"Войти в аккаунт\"")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Перейти в личный кабинет")
    public void clickPersonalAccountLink() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountLink)).click();
    }

    @Step("Проверить отображение кнопки оформления заказа")
    public boolean isOrderButtonDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Перейти к разделу \"Булки\"")
    public void clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
    }

    @Step("Перейти к разделу \"Соусы\"")
    public void clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
    }

    @Step("Перейти к разделу \"Начинки\"")
    public void clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
    }

    @Step("Проверить, что выбран раздел \"Булки\"")
    public boolean isBunsTabSelected() {
        try {
            return wait.until(ExpectedConditions.attributeContains(bunsTab, "class", "tab_tab_type_current__"));
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить, что выбран раздел \"Соусы\"")
    public boolean isSaucesTabSelected() {
        try {
            return wait.until(ExpectedConditions.attributeContains(saucesTab, "class", "tab_tab_type_current__"));
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить, что выбран раздел \"Начинки\"")
    public boolean isFillingsTabSelected() {
        try {
            return wait.until(ExpectedConditions.attributeContains(fillingsTab, "class", "tab_tab_type_current__"));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
