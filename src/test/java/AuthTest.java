import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.DriverFactory;
import org.example.pages.AuthPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthTest {
    private WebDriver driver;
    private AuthPage signInPage;


    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void invalidLoginTest(String browser) {

        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            signInPage = new AuthPage(driver);
            signInPage.open();
            signInPage.login(
                    "wrong@email.com",
                    "wrongpassword"
            );

            Assertions.assertTrue(
                    signInPage.isErrorMessageDisplayed()
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void openLoginPageTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            signInPage = new AuthPage(driver);
            signInPage.open();
            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("signin")
            );
        } finally {
            driver.quit();
        }
    }

    @Test
    public void longPasswordTest(){
        signInPage.login(
                "wrong@email.com",
                "123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789123456789"
        );

        Assertions.assertTrue(
                signInPage.isLongMessageDisplayed()
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void loginFormElementsTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            signInPage = new AuthPage(driver);
            signInPage.open();
            Assertions.assertTrue(
                    driver.getPageSource().contains("email")
            );

            Assertions.assertTrue(
                    driver.getPageSource().contains("password")
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void goToSignUpTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            signInPage = new AuthPage(driver);
            signInPage.open();
            signInPage.goToSignUp();

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("signup")
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void goToForgotPasswordPageTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            signInPage = new AuthPage(driver);
            signInPage.open();
            signInPage.goToForgotPassPage();

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("password")
            );

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("forgot")
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void goToPrivacyPageTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            signInPage = new AuthPage(driver);
            signInPage.open();
            signInPage.goToPrivacy();

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("privacy")
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void goToTermsPageTest(String browser){
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            signInPage = new AuthPage(driver);
            signInPage.open();
            signInPage.goToTerms();

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("terms")
            );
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
