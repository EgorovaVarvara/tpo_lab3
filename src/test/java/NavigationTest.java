import org.example.DriverFactory;
import org.example.pages.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NavigationTest {
    private WebDriver driver;

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    void navigateBackTest2(String browser) {

        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();

            HomePage homePage = new HomePage(driver);

            homePage.open();
            homePage.acceptCookiesIfPresent();
            homePage.navigate();

            driver.navigate().back();

            Assertions.assertTrue(
                    driver.getPageSource().contains("Искать табы")
            );

        } finally {
            driver.quit();
        }
    }


    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void openExistingTabByUrlTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/a/wsa/tab-s922");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(webDriver ->
                            webDriver.getTitle() != null && !webDriver.getTitle().isEmpty()
                    );

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("tab-s922")
            );
            Assertions.assertTrue(driver.getPageSource().contains("De Profundis"));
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