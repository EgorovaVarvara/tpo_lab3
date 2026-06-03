import org.example.DriverFactory;
import org.example.pages.AuthPage;
import org.example.pages.MyTabsPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.*;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyTabsTest {

    private WebDriver driver;

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void createPlaylistTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/signin");
            AuthPage authPage = new AuthPage(driver);

            authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(text(),'qwerty12')]")
                    ));
            driver.get("https://www.songsterr.com/playlists");
            MyTabsPage tabPage = new MyTabsPage(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("xDtWnW_header")
            ));

            WebElement createPlaylistButton = wait.until(ExpectedConditions.elementToBeClickable(tabPage.createPlaylistButton));
            createPlaylistButton.click();

            tabPage.typeName("qwerty");
            WebElement playlistNameField = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(tabPage.playlistNameField));
            playlistNameField.sendKeys(Keys.ENTER);

            WebElement playlistList = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(tabPage.playlistList));
            Assertions.assertTrue(playlistList.getText().contains("qwerty"));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void addToPlaylistTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/signin");
            AuthPage authPage = new AuthPage(driver);

            authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(text(),'qwerty12')]")
                    ));
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait1.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );
            driver.get("https://www.songsterr.com/favorites");
            MyTabsPage tabPage = new MyTabsPage(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("xDtWnW_header")
            ));
            wait.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );

            WebElement song = wait.until(
                    ExpectedConditions.presenceOfElementLocated(tabPage.songName)
            );
            String songName = song.getText();
            System.out.println(songName);
            WebElement addToPlaylistButton = wait.until(ExpectedConditions.presenceOfElementLocated(tabPage.addToPlaylistButton));
            addToPlaylistButton.click();

            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(tabPage.dropdown));
            WebElement playlist = dropdown.findElement(
                    By.xpath(".//button[contains(@class,'dropdownDelete')]")
            );
            playlist.click();


            driver.get("https://www.songsterr.com/playlists");

            WebElement playlistSongs = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(tabPage.playlistSongs));

            Assertions.assertTrue(playlistSongs.getText().contains(songName));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void deleteFromPlaylistTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/signin");
            AuthPage authPage = new AuthPage(driver);

            authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(text(),'qwerty12')]")
                    ));
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait1.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );
            driver.get("https://www.songsterr.com/playlists");
            MyTabsPage tabPage = new MyTabsPage(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("xDtWnW_header")
            ));
            wait.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );

            WebElement addToPlaylistButton = wait.until(ExpectedConditions.presenceOfElementLocated(tabPage.addToPlaylistButton));
            addToPlaylistButton.click();

            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(tabPage.dropdown));
            WebElement song = wait.until(
                    ExpectedConditions.presenceOfElementLocated(tabPage.songName)
            );
            String songName = song.getText();

            WebElement deleteButton = dropdown.findElement(
                    By.xpath(".//button[contains(@class,'dropdownDelete')]")
            );
            deleteButton.click();


            wait.until(driver1 ->
                    !driver1.findElements(tabPage.playlistSongs).isEmpty()
                            || !driver1.findElements(tabPage.stub).isEmpty()
            );

            if (!driver.findElements(tabPage.playlistSongs).isEmpty()) {

                WebElement playlistSongs =
                        driver.findElement(tabPage.playlistSongs);

                Assertions.assertTrue(
                        playlistSongs.getText().contains(songName)
                );

            } else {

                WebElement stub =
                        driver.findElement(tabPage.stub);

                Assertions.assertTrue(
                        stub.getText().contains("Плейлист пуст")
                );
            }
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void searchInPlaylistTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/signin");
            AuthPage authPage = new AuthPage(driver);

            authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(text(),'qwerty12')]")
                    ));
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait1.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );
            driver.get("https://www.songsterr.com/playlists");
            MyTabsPage tabPage = new MyTabsPage(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("xDtWnW_header")
            ));
            WebElement song = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.presenceOfElementLocated(tabPage.songName));
            String songName = song.getText();

            tabPage.searchSong(songName);

            WebElement playlistSongs = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(tabPage.playlistSongs));

            Assertions.assertTrue(playlistSongs.getText().contains(songName));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void searchInFavoritesTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/signin");
            AuthPage authPage = new AuthPage(driver);

            authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(text(),'qwerty12')]")
                    ));
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait1.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );
            driver.get("https://www.songsterr.com/favorites");
            MyTabsPage tabPage = new MyTabsPage(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("xDtWnW_header")
            ));
            wait.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );

            WebElement song = wait.until(
                    ExpectedConditions.presenceOfElementLocated(tabPage.songName)
            );
            String songName = song.getText();
            System.out.println(songName);

            tabPage.searchSong(songName);

            WebElement favoriteSongs = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(tabPage.favoritesList));

            Assertions.assertTrue(favoriteSongs.getText().contains(songName));
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void deletePlaylistTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/signin");
            AuthPage authPage = new AuthPage(driver);

            authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(text(),'qwerty12')]")
                    ));
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait1.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );
            driver.get("https://www.songsterr.com/playlists");
            MyTabsPage tabPage = new MyTabsPage(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("xDtWnW_header")
            ));
            wait.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );

            Actions actions = new Actions(driver);

            WebElement playlist = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tabPage.playlistName
                    )
            );
            String playlistName = playlist.getText();

            actions.moveToElement(playlist).perform();

            WebElement deleteButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tabPage.deletePlaylistButton
                    )
            );

            deleteButton.click();
            deleteButton.click();

            wait.until(driver1 ->
                    !driver1.findElements(tabPage.playlistList).isEmpty()
                            || !driver1.findElements(tabPage.stub).isEmpty()
            );

            if (!driver.findElements(tabPage.playlistList).isEmpty()) {
                WebElement playlistList =
                        driver.findElement(tabPage.playlistList);
                Assertions.assertFalse(playlistList.getText().contains(playlistName));
            } else {
                WebElement stub =
                        driver.findElement(tabPage.stub);
                Assertions.assertTrue(stub.getText().contains("У вас нет плейлистов"));
            }
        } finally {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "firefox"})
    public void renamePlaylistTest(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        try {
            driver.manage().window().maximize();
            driver.get("https://www.songsterr.com/signin");
            AuthPage authPage = new AuthPage(driver);

            authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(text(),'qwerty12')]")
                    ));
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait1.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );
            driver.get("https://www.songsterr.com/playlists");
            MyTabsPage tabPage = new MyTabsPage(driver);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.className("xDtWnW_header")
            ));
            wait.until(driver1 ->
                    ((JavascriptExecutor) driver1)
                            .executeScript("return document.readyState")
                            .equals("complete")
            );

            Actions actions = new Actions(driver);

            WebElement oldPlaylist = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tabPage.playlistName
                    )
            );
            String oldPlaylistName = oldPlaylist.getText();

            actions.moveToElement(oldPlaylist).perform();

            WebElement renameButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            tabPage.renamePlaylistButton
                    )
            );
            renameButton.click();

            WebElement editForm = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(tabPage.editPlaylistNameForm));
            WebElement newPlaylistNameField = editForm.findElement(By.tagName("textarea"));
            newPlaylistNameField.sendKeys("qwerty");
            newPlaylistNameField.sendKeys(Keys.ENTER);

            WebElement newPlaylist = wait.until(
                    ExpectedConditions.presenceOfElementLocated(tabPage.playlistName)
            );
            String newPlaylistName = newPlaylist.getText();

            Assertions.assertNotEquals(oldPlaylistName, newPlaylistName);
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