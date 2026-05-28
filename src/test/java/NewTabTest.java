import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.AuthPage;
import org.example.pages.NewTabPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
                "evorovarvara7@gmail.com",
                "qwerty"
        );
        newTabPage.open();
        newTabPage.enterYTLink("https://www.youtube.com/watch?v=nOeJuoFs6sM");
        newTabPage.submitAITranscription();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(driver ->
                !driver.getCurrentUrl().contains("new"));
        Assertions.assertTrue(driver.getCurrentUrl().contains("mytabs"));
    }

    @Test
    public void changeInputTest(){
        newTabPage.open();
        if(newTabPage.isInputLink()){
            newTabPage.switchInputToFile();
            Assertions.assertTrue(newTabPage.isInputFile());

            newTabPage.switchInputToLink();
            Assertions.assertTrue(newTabPage.isInputLink());
        } else if (newTabPage.isInputFile()){
            newTabPage.switchInputToLink();
            Assertions.assertTrue(newTabPage.isInputLink());

            newTabPage.switchInputToFile();
            Assertions.assertTrue(newTabPage.isInputFile());
        }
    }

    @Test
    public void createEmptyTabUnregisteredTest(){
        newTabPage.open();
        newTabPage.createEmptyTab();

        Assertions.assertTrue(driver.getCurrentUrl().contains("signin"));

    }

    @Test
    public void createEmptyTabLoginTest(){
        authPage.open();
        authPage.login(
                "evorovarvara7@gmail.com",
                "qwerty"
        );
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(driver ->
                !driver.getCurrentUrl().contains("signin")
        );
        newTabPage.open();
        newTabPage.createEmptyTab();

        wait.until(driver ->
                !driver.getCurrentUrl().contains("new"));
        System.out.println(driver.getCurrentUrl());
        Assertions.assertTrue(driver.getCurrentUrl().contains("unknown-artist"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
