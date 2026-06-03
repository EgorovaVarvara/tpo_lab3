import org.example.DriverFactory;
import org.example.pages.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchTest {

    private WebDriver driver;

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void searchValidInputTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            HomePage homePage = new HomePage(driver);

            homePage.open();
            homePage.acceptCookiesIfPresent();
            homePage.searchSong("Metallica Nothing Else Matters");

            Assertions.assertTrue(driver.getPageSource().contains("Metallica"));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void searchErrorInputTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            HomePage homePage = new HomePage(driver);

            homePage.open();
            homePage.acceptCookiesIfPresent();
            homePage.searchSong("Metallika");

            Assertions.assertTrue(driver.getPageSource().contains("Metallica"));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void searchInvalidInputTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            HomePage homePage = new HomePage(driver);

            homePage.open();
            homePage.acceptCookiesIfPresent();
            homePage.searchSong("dfxgchjhkjl");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(homePage.noResultsMessage));

            Assertions.assertTrue(
                    driver.findElements(homePage.noResultsMessage).size() > 0
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void searchWithFiltersTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            HomePage homePage = new HomePage(driver);

            homePage.open();
            homePage.acceptCookiesIfPresent();


            By firstResult = By.xpath("(//div[@data-field='name'])[1]");
            String oldFirstResult = driver.findElement(firstResult).getText();

            homePage.setFilters();
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(driver1 ->
                            !driver1.findElement(firstResult).getText().equals(oldFirstResult)
                    );

            Assertions.assertTrue(
                    driver.findElement(firstResult).getText().contains("End of You")
            );
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void searchWithNothingTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {

            driver.manage().window().maximize();
            HomePage homePage = new HomePage(driver);

            homePage.open();
            homePage.acceptCookiesIfPresent();


            By firstResult = By.xpath("(//div[@data-field='name'])[1]");
            String oldFirstResult = driver.findElement(firstResult).getText();


            homePage.searchSong("");
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(driver1 ->
                            driver1.findElement(firstResult).getText().equals(oldFirstResult)
                    );

            Assertions.assertEquals(
                    driver.findElement(firstResult).getText(),
                    oldFirstResult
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