import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.DriverFactory;
import org.example.pages.AccountPage;
import org.example.pages.AuthPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountTest {
    private WebDriver driver;
    private AuthPage authPage;
    private AccountPage accountPage;


    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void logoutTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.logout();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(driver1 ->
                    driver1.getCurrentUrl().contains("signin"));

            Assertions.assertTrue(driver.getCurrentUrl().contains("signin"));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void plusTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.clickPlus();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(driver1 ->
                    driver1.getCurrentUrl().contains("plus"));

            Assertions.assertTrue(driver.getCurrentUrl().contains("plus"));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void changeNameTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.changeName("qwerty12");
            accountPage.submitChangeName();

            Assertions.assertTrue(accountPage.isChangeNameMessageDisplayed());

            accountPage.open();
            accountPage.changeName("qwerty12");

            Assertions.assertFalse(accountPage.ifSubmitNameButtonEnabled());
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void changeEmptyNameTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.changeName("");

            Assertions.assertFalse(accountPage.ifSubmitNameButtonEnabled());
        } finally {
            driver.quit();
        }
    }


    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void changeEmptyPasswordTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.changePassword("", "");

            Assertions.assertTrue(accountPage.isWrongFormInputMessageDisplayed());
            Assertions.assertTrue(accountPage.isWrongPasswordErrorMessageDisplayed());
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void changeUnmatchedPasswordTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.changePassword("qwerty", "qwert");

            Assertions.assertTrue(accountPage.isWrongFormInputMessageDisplayed());
            Assertions.assertTrue(accountPage.isUnmatchedPasswordsErrorMessage());
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void changePasswordTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.changePassword("qwerty", "qwerty");

            Assertions.assertTrue(accountPage.isChangePasswordMessageDisplayed());
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void openPrivacyTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.openPrivacy();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(driver1 ->
                    driver1.getCurrentUrl().contains("privacy"));

            Assertions.assertTrue(driver.getCurrentUrl().contains("privacy"));
        } finally {
            driver.quit();
        }
    }

    @Test
    public void changeLongPasswordTest(){
        accountPage.changePassword(
                "123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890",
                "123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890"
                );

        Assertions.assertTrue(accountPage.isWrongFormInputMessageDisplayed());
        Assertions.assertTrue(accountPage.isWrongPasswordErrorMessageDisplayed());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void openTermsTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);
        try {

            driver.manage().window().maximize();
            authPage = new AuthPage(driver);
            authPage.open();
            authPage.login(
                    "1tashkinova.2017@inbox.ru",
                    "qwerty"
            );
            accountPage = new AccountPage(driver);
            accountPage.open();
            accountPage.openTerms();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(driver1 ->
                    driver1.getCurrentUrl().contains("terms"));

            Assertions.assertTrue(driver.getCurrentUrl().contains("terms"));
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
