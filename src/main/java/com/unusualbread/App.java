package com.unusualbread;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class App {
    public static void main(String[] args) {
        String chromeDriverPath = "/usr/bin/chromedriver";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--disable-dpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--ignore-certificate-errors");

        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(new java.io.File(chromeDriverPath))
                .usingAnyFreePort()
                .build();

        WebDriver driver = null;
        try {
            driver = new ChromeDriver(service, options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            String url = "http://qa-stand-login.inzhenerka.tech/login";
            System.out.println("Opening " + url);
            driver.get(url);

            String title = driver.getTitle();
            System.out.println("Page title " + title);

            Thread.sleep(5000);
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(2);
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
