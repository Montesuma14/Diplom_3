package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.ForgotPasswordPage;
import models.LoginPage;
import models.MainPage;
import models.RegistrationPage;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.UserSteps;
import support.User;

import static org.junit.Assert.assertTrue;

public class UserLoginTests extends BaseTest {
    private User user;
    private String accessToken;

    @Before
    public void createTestUser() {
        user = new User(User.generateRandomEmail(), "password123", "TestUser");
        Response response = UserSteps.sendPostRequestUser(user);
        accessToken = response.jsonPath().getString("accessToken");
        UserSteps.compareRequestStatusCode(response, 200);
        UserSteps.compareRequestSuccess(response);
    }

    @Test
    @DisplayName("Вход через кнопку на главной странице")
    @Description("Проверка входа через кнопку \"Войти в аккаунт\"")
    public void loginFromMainPageTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        new LoginPage(driver).login(user);
        assertTrue("После входа кнопка оформления заказа не отображается", mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через личный кабинет")
    @Description("Проверка входа через кнопку \"Личный кабинет\"")
    public void loginFromPersonalAccountTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountLink();
        new LoginPage(driver).login(user);
        assertTrue("После входа кнопка оформления заказа не отображается", mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход со страницы регистрации")
    @Description("Проверка входа через ссылку на странице регистрации")
    public void loginFromRegistrationPageTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegistrationLink();
        new RegistrationPage(driver).clickLoginLink();
        loginPage.login(user);
        assertTrue("После входа кнопка оформления заказа не отображается", mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход со страницы восстановления пароля")
    @Description("Проверка входа через ссылку на странице восстановления пароля")
    public void loginFromForgotPasswordPageTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickForgotPasswordLink();
        new ForgotPasswordPage(driver).clickLoginLink();
        loginPage.login(user);
        assertTrue("После входа кнопка оформления заказа не отображается", mainPage.isOrderButtonDisplayed());
    }

    @After
    public void deleteTestUser() {
        if (accessToken != null) {
            Response response = UserSteps.sendDeleteRequestUser(accessToken);
            UserSteps.compareRequestStatusCode(response, 202);
            UserSteps.compareRequestSuccess(response);
        }
    }
}
