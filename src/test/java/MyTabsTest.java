import org.example.DriverFactory;
import org.example.pages.AuthPage;
import org.example.pages.MyTabsPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.*;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyTabsTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");

        driver = DriverFactory.createDriver(browser);

        driver.manage().window().maximize();
        login();
    }

    @Test
    public void createPlaylistTest() {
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
    }

    @Test
    public void addToPlaylistTest() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait1.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
        driver.get("https://www.songsterr.com/favorites");
        MyTabsPage tabPage = new MyTabsPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("xDtWnW_header")
        ));
        wait.until(driver ->
                ((JavascriptExecutor) driver)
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
    }

    @Test
    public void deleteFromPlaylistTest() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait1.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
        driver.get("https://www.songsterr.com/playlists");
        MyTabsPage tabPage = new MyTabsPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("xDtWnW_header")
        ));
        wait.until(driver ->
                ((JavascriptExecutor) driver)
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


        wait.until(driver ->
                !driver.findElements(tabPage.playlistSongs).isEmpty()
                        || !driver.findElements(tabPage.stub).isEmpty()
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
    }

    @Test
    public void searchInPlaylistTest() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait1.until(driver ->
                ((JavascriptExecutor) driver)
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
    }

    @Test
    public void searchInFavoritesTest() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait1.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
        driver.get("https://www.songsterr.com/favorites");
        MyTabsPage tabPage = new MyTabsPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("xDtWnW_header")
        ));
        wait.until(driver ->
                ((JavascriptExecutor) driver)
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
    }

    @Test
    public void deletePlaylistTest() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait1.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
        driver.get("https://www.songsterr.com/playlists");
        MyTabsPage tabPage = new MyTabsPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("xDtWnW_header")
        ));
        wait.until(driver ->
                ((JavascriptExecutor) driver)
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

        wait.until(driver ->
                !driver.findElements(tabPage.playlistList).isEmpty()
                        || !driver.findElements(tabPage.stub).isEmpty()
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

    }

    @Test
    public void renamePlaylistTest() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait1.until(driver ->
                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete")
        );
        driver.get("https://www.songsterr.com/playlists");
        MyTabsPage tabPage = new MyTabsPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("xDtWnW_header")
        ));
        wait.until(driver ->
                ((JavascriptExecutor) driver)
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
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void login() {
        driver.get("https://www.songsterr.com/signin");
        AuthPage authPage = new AuthPage(driver);

        authPage.login("1tashkinova.2017@inbox.ru", "qwerty");

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(text(),'qwerty1234')]")
                ));
    }
}