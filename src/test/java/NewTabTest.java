import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.DriverFactory;
import org.example.pages.AuthPage;
import org.example.pages.NewTabPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewTabTest {
    private WebDriver driver;
    private AuthPage authPage;
    private NewTabPage newTabPage;

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void unregisterUserTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            newTabPage = new NewTabPage(driver);
            newTabPage.open();
            newTabPage.enterYTLink("https://www.youtube.com/watch?v=nOeJuoFs6sM");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(driver ->
//                newTabPage.isSubmitButtonPresent());

            newTabPage.submitAITranscription();
            Assertions.assertTrue(driver.getCurrentUrl().contains("signin"));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void transcribeTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            newTabPage = new NewTabPage(driver);
            authPage.open();
            authPage.login(
                    "evorovarvara7@gmail.com",
                    "qwerty"
            );
            newTabPage.open();
            newTabPage.enterYTLink("https://www.youtube.com/watch?v=nOeJuoFs6sM");
            newTabPage.submitAITranscription();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(driver1 ->
                    !driver1.getCurrentUrl().contains("new"));
            Assertions.assertTrue(driver.getCurrentUrl().contains("mytabs"));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void changeInputTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            newTabPage = new NewTabPage(driver);
            newTabPage.open();
            if (newTabPage.isInputLink()) {
                newTabPage.switchInputToFile();
                Assertions.assertTrue(newTabPage.isInputFile());

                newTabPage.switchInputToLink();
                Assertions.assertTrue(newTabPage.isInputLink());
            } else if (newTabPage.isInputFile()) {
                newTabPage.switchInputToLink();
                Assertions.assertTrue(newTabPage.isInputLink());

                newTabPage.switchInputToFile();
                Assertions.assertTrue(newTabPage.isInputFile());
            }
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void createEmptyTabUnregisteredTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            newTabPage = new NewTabPage(driver);
            newTabPage.open();
            newTabPage.createEmptyTab();

            Assertions.assertTrue(driver.getCurrentUrl().contains("signin"));
        } finally {
            driver.quit();
        }

    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void createEmptyTabLoginTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            newTabPage = new NewTabPage(driver);
            authPage.open();
            authPage.login(
                    "evorovarvara7@gmail.com",
                    "qwerty"
            );
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(driver1 ->
                    !driver1.getCurrentUrl().contains("signin")
            );
            newTabPage.open();
            newTabPage.createEmptyTab();

            wait.until(driver1 ->
                    !driver1.getCurrentUrl().contains("new"));
            System.out.println(driver.getCurrentUrl());
            Assertions.assertTrue(driver.getCurrentUrl().contains("unknown-artist"));
        } finally {
            driver.quit();
        }
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
