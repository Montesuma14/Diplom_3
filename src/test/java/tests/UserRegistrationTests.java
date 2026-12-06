package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.LoginPage;
import models.MainPage;
import models.RegistrationPage;
import org.junit.After;
import org.junit.Test;
import steps.UserSteps;
import support.User;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class UserRegistrationTests extends BaseTest {
    private User user;
    private String accessToken;

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Регистрация пользователя с паролем из шести символов")
    public void successfulRegistrationTest() {
        user = new User(User.generateRandomEmail(), "123456", "TestUser");
        new MainPage(driver).clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegistrationLink();
        new RegistrationPage(driver).register(user);
        assertTrue("После регистрации форма входа не отображается", loginPage.isLoginFormDisplayed());

        Response loginResponse = UserSteps.sendPostRequestUserLogin(user);
        UserSteps.compareRequestStatusCode(loginResponse, 200);
        UserSteps.compareRequestSuccess(loginResponse);
        accessToken = loginResponse.jsonPath().getString("accessToken");
        assertTrue("API не вернул токен пользователя", accessToken != null && !accessToken.isBlank());
    }

    @Test
    @DisplayName("Регистрация с некорректным паролем")
    @Description("Проверка сообщения об ошибке для пароля из пяти символов")
    public void registrationWithIncorrectPasswordTest() {
        user = new User(User.generateRandomEmail(), "12345", "TestUser");
        new MainPage(driver).clickLoginButton();
        new LoginPage(driver).clickRegistrationLink();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.register(user);
        assertEquals("Текст ошибки пароля не совпадает", "Некорректный пароль", registrationPage.getPasswordErrorText());
    }

    @After
    public void deleteTestUser() {
        if (user == null) {
            return;
        }
        if (accessToken == null || accessToken.isBlank()) {
            Response loginResponse = UserSteps.sendPostRequestUserLogin(user);
            if (loginResponse.statusCode() == 401) {
                return;
            }
            UserSteps.compareRequestStatusCode(loginResponse, 200);
            UserSteps.compareRequestSuccess(loginResponse);
            accessToken = loginResponse.jsonPath().getString("accessToken");
        }
        Response deleteResponse = UserSteps.sendDeleteRequestUser(accessToken);
        UserSteps.compareRequestStatusCode(deleteResponse, 202);
        UserSteps.compareRequestSuccess(deleteResponse);
    }
}
