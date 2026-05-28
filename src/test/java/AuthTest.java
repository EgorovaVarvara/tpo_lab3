import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.DriverFactory;
import org.example.pages.AuthPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthTest {
    private WebDriver driver;
    private AuthPage signInPage;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "firefox");

        driver = DriverFactory.createDriver(browser);

        driver.manage().window().maximize();
        signInPage = new AuthPage(driver);
        signInPage.open();
    }

    @Test
    public void invalidLoginTest() {

        signInPage.login(
                "wrong@email.com",
                "wrongpassword"
        );

        Assertions.assertTrue(
                signInPage.isErrorMessageDisplayed()
        );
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

    @Test
    public void openLoginPageTest() {

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("signin")
        );
    }

    @Test
    public void loginFormElementsTest() {

        Assertions.assertTrue(
                driver.getPageSource().contains("email")
        );

        Assertions.assertTrue(
                driver.getPageSource().contains("password")
        );
    }

    @Test
    public void goToSignUpTest() {

        signInPage.goToSignUp();

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("signup")
        );
    }

    @Test
    public void goToForgotPasswordPageTest(){

        signInPage.goToForgotPassPage();

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("password")
        );

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("forgot")
        );
    }

    @Test
    public void goToPrivacyPageTest(){

        signInPage.goToPrivacy();

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("privacy")
        );
    }

    @Test
    public void goToTermsPageTest(){

        signInPage.goToTerms();

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("terms")
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
