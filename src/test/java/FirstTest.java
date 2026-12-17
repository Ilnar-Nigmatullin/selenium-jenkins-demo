import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class FirstTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");

        File linuxChromium = new File("/usr/bin/chromium");
        File linuxDriver = new File("/usr/bin/chromedriver");

        if (linuxChromium.exists()) {
            options.setBinary(linuxChromium.getAbsolutePath());
        }
        if (linuxDriver.exists()) {
            System.setProperty("webdriver.chrome.driver", linuxDriver.getAbsolutePath());
        }

        driver = new ChromeDriver(options);
    }

    @Test
    public void checkExampleDomainTest() {
        // 1. Открываем тестовый сайт
        driver.get("https://www.saucedemo.com/");

        // 2. Проверяем заголовок вкладки браузера
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 3. Проверяем, что открылся каталог товаров
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertNotNull(currentUrl);
        Assertions.assertTrue(currentUrl.contains("inventory.html"), "Не удалось перейти в каталог после входа");
    }

    @Test
    public void wrongPasswordTest() {
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        WebElement wrongLoginOrPasswordMessage = driver.findElement(By.cssSelector("[data-test='error']"));
        String errorText = wrongLoginOrPasswordMessage.getText();
        Assertions.assertNotNull(errorText);
        Assertions.assertEquals("Epic sadface: Username and password do not match any user in this service", errorText);
    }

    @AfterEach
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}
