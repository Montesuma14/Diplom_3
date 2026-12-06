package tests;

import io.qameta.allure.Allure;
import java.io.File;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;

public class BaseTest {
    protected WebDriver driver;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        Allure.parameter("browser", browser);
        Allure.getLifecycle().updateTestCase(result -> {
            result.setName("[" + browser + "] " + result.getName());
            result.setHistoryId(result.getHistoryId() + "-" + browser);
        });
        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "yandex":
                String driverPath = System.getProperty("yandex.driver", "drivers/yandexdriver.exe");
                ChromeDriverService service = new ChromeDriverService.Builder()
                        .usingDriverExecutable(new File(driverPath))
                        .build();
                driver = new ChromeDriver(service);
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
        driver.manage().window().maximize();
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
