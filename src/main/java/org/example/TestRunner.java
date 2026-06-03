package org.example;

import org.openqa.selenium.WebDriver;

import java.util.function.Consumer;

public class TestRunner {
    public static void run(Consumer<WebDriver> testLogic) {

        Thread chrome = new Thread(() -> {
            WebDriver driver = DriverFactory.createDriver("chrome");
            try {
                testLogic.accept(driver);
                System.out.println(
                        Thread.currentThread().getName());

            } finally {
                driver.quit();
            }
        });

        Thread firefox = new Thread(() -> {
            WebDriver driver = DriverFactory.createDriver("firefox");
            try {
                testLogic.accept(driver);
                System.out.println(
                        Thread.currentThread().getName());

            } finally {
                driver.quit();
            }
        });

        chrome.start();
        firefox.start();

        try {
            chrome.join();
            firefox.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

