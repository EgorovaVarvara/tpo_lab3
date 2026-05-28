import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.AuthPage;
import org.example.pages.NewTabPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewTabTest {
    private WebDriver driver;
    private AuthPage authPage;
    private NewTabPage newTabPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        authPage = new AuthPage(driver);
        newTabPage = new NewTabPage(driver);
    }

    @Test
    public void unregisterUserTest(){
        newTabPage.open();
        newTabPage.enterYTLink("https://www.youtube.com/watch?v=nOeJuoFs6sM");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(driver ->
//                newTabPage.isSubmitButtonPresent());

        newTabPage.submitAITranscription();

        Assertions.assertTrue(driver.getCurrentUrl().contains("signin"));
    }

    @Test
    public void transcribeTest(){
        authPage.open();
        authPage.login(
                "tashkinova.2017@inbox.ru",
                "qwerty"
        );
        newTabPage.open();
        newTabPage.enterYTLink("https://www.youtube.com/watch?v=nOeJuoFs6sM");
        newTabPage.submitAITranscription();
        Assertions.assertTrue(driver.getCurrentUrl().contains("mytabs"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
