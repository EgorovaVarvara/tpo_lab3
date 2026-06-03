import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.DriverFactory;
import org.example.pages.AuthPage;
import org.example.pages.RegPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegTest {
    private WebDriver driver;
    private RegPage signUpPage;

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void goToSignInTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.goToSignIn();

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("signin")
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void emptyFormTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "",
                    "",
                    "",
                    false
            );

            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );

            Assertions.assertTrue(
                    signUpPage.isEmptyInputErrorMessageDisplayed()
            );

            Assertions.assertTrue(
                    signUpPage.isEmptyCheckboxErrorMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void emptyNameTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "",
                    "evorovarvar@gmail.com",
                    "12345",
                    true
            );
            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );
            Assertions.assertTrue(
                    signUpPage.isEmptyInputErrorMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void emptyEmailTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "12345",
                    "",
                    "12345",
                    true
            );
            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );
            Assertions.assertTrue(
                    signUpPage.isEmptyInputErrorMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }


    @Test
    public void longNameTest(){
        signUpPage.login(
                "123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890",
                "evorovarvar@gmail.com",
                "12345",
                true
        );
        Assertions.assertTrue(
                signUpPage.isWrongFormInputErrorMessageDisplayed()
        );
        Assertions.assertTrue(
                signUpPage.isLongNameMessageDisplayed()
        );
    }

    @Test
    public void emptyEmailTest() {
        signUpPage.login(
                "12345",
                "",
                "12345",
                true
        );
        Assertions.assertTrue(
                signUpPage.isWrongFormInputErrorMessageDisplayed()
        );
        Assertions.assertTrue(
                signUpPage.isEmptyInputErrorMessageDisplayed()
        );

    }


    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void wrongEmailTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "12345",
                    "12345",
                    "12345",
                    true
            );

            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );

            Assertions.assertTrue(
                    signUpPage.isWrongEmailMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void existingEmailTest(String browser) throws InterruptedException {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "12345",
                    "evorovarvara7@gmail.com",
                    "12345",
                    true
            );

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            wait.until(driver1 ->
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );

            wait.until(driver1 ->
                    signUpPage.isWrongEmailMessageDisplayed()
            );

            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );
            Assertions.assertTrue(
                    signUpPage.isWrongEmailMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void emptyPasswordTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "12345",
                    "evorovarvara7@gmail.com",
                    "",
                    true
            );

            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void shortPasswordTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "12345",
                    "evorovarvara7@gmail.com",
                    "123",
                    true
            );

            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );

            Assertions.assertTrue(
                    signUpPage.isWrongPasswordErrorMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void unclickedCheckboxTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            signUpPage = new RegPage(driver);
            signUpPage.open();
            signUpPage.login(
                    "12345",
                    "evorovarvara7@gmail.com",
                    "123",
                    false
            );

            Assertions.assertTrue(
                    signUpPage.isWrongFormInputErrorMessageDisplayed()
            );

        } finally {
            driver.quit();
        }
    }

    @Test
    public void longPasswordTest(){
        signUpPage.login(
                "12345",
                "evorovarvara7@gmail.com",
                "123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890123234567890",
                true
        );

        Assertions.assertTrue(
                signUpPage.isWrongFormInputErrorMessageDisplayed()
        );

        Assertions.assertTrue(
                signUpPage.isWrongPasswordErrorMessageDisplayed()
        );
    }

    @Test
    public void unclickedCheckboxTest(){
        signUpPage.login(
                "12345",
                "evorovarvara7@gmail.com",
                "123",
                false
        );

        Assertions.assertTrue(
                signUpPage.isWrongFormInputErrorMessageDisplayed()
        );

        Assertions.assertTrue(
                signUpPage.isEmptyCheckboxErrorMessageDisplayed()
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
