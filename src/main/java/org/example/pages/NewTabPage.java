package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewTabPage extends BasePage{

    private final By fileInput =
            By.xpath("//input[@type='file']");

    private final By YTLinkSwitchButton =
            By.xpath("//button[contains(., 'YouTube')]");

    private final By linkInput =
            By.xpath("//input[@name='ytLink']");

    private final By fileSwitchButton =
            By.xpath("//button[contains(., 'аудиофайл')]");

    private final By registeredSubmitAIButton =
            By.xpath(
                    "//button[contains(.,'Транскрибировать таб')] " +
                            "| //a[contains(.,'Транскрибировать таб')]"
            );

    private final By unregisteredSubmitAIButton =
            By.xpath("//a[@href='/signin?next=ai' and contains(.,'Транскрибировать')]");

    private final By transcribePreviewButton =
            By.xpath("//button[@aria-label='Транскрибировать превью']");

    private final By createAnywaysButton =
            By.xpath("//button[contains(., 'в любом случае')]");

    private final By emptyTabButton =
            By.xpath("//button[@aria-label='Создать пустой таб'] " +
                    "| //a[contains(., 'Создать пустой таб')]");

    private final By wrongFormInputErrorMessage =
            By.xpath("//*[contains(text(),'повторите попытку')]");

    private final By emptyLinkMessage =
            By.xpath("//*[contains(text(), 'пустым')]");

    private final By wrongLinkMessage =
            By.xpath("//*[contains(text(), 'ссылаться на видео YouTube')]");

    private final By emptyFileMessage =
            By.xpath("//*[contains(text(),'выберите файл')]");

    public NewTabPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://www.songsterr.com/new");
    }

    public void switchInputToFile(){
        click(fileSwitchButton);
    }

    public void switchInputToLink(){
        click(YTLinkSwitchButton);
    }


    public void submitAITranscription(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(driver ->
                driver.findElement(registeredSubmitAIButton).isDisplayed()
                        || driver.findElement(unregisteredSubmitAIButton).isDisplayed()
        );

        if (!driver.findElements(registeredSubmitAIButton).isEmpty()
                && driver.findElement(registeredSubmitAIButton).isDisplayed()) {

            click(registeredSubmitAIButton);
            System.out.println("registered button clicked");

            wait.until(driver ->
                    driver.findElement(transcribePreviewButton).isDisplayed()
            );

            if (!driver.findElements(transcribePreviewButton).isEmpty()
                    && driver.findElement(transcribePreviewButton).isDisplayed()) {

                click(transcribePreviewButton);
                System.out.println("Transcribe clicked");

                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(createAnywaysButton)
                );

                click(createAnywaysButton);
                System.out.println("Create anyways clicked");
            }

        } else if (!driver.findElements(unregisteredSubmitAIButton).isEmpty()
                && driver.findElement(unregisteredSubmitAIButton).isDisplayed()) {

            click(unregisteredSubmitAIButton);
            System.out.println("unregistered button clicked");

        } else {
            System.out.println("Nothing was clicked");
        }


    }

    public void createEmptyTab(){
        click(emptyTabButton);
    }

    public void enterYTLink(String link){
        type(linkInput, link);
    }

    public boolean isInputFile(){
        return isDisplayed(fileInput);
    }

    public boolean isInputLink(){
        return isDisplayed(linkInput);
    }

    public boolean isWrongFormInputMessageDisplayed(){
        return isDisplayed(wrongFormInputErrorMessage);
    }

    public boolean isEmptyLinkMessageDisplayed(){
        return isDisplayed(emptyLinkMessage);
    }

    public boolean isWrongLinkMessageDisplayed(){
        return isDisplayed(wrongLinkMessage);
    }

    public boolean isEmptyFileMessageDisplayed(){
        return isDisplayed(emptyFileMessage);
    }
}
