package grdsaucedemo.hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver(){
        return driver.get();
    }

    @Before
    public void setUp(){
        final var chromeOptions = new ChromeOptions();

        if(System.getProperty("headless") != null){
            chromeOptions.addArguments("--headless=new");
        }

        final var chromeDriver = new ChromeDriver(chromeOptions);
        chromeDriver.manage().window().maximize();
        chromeDriver.manage().deleteAllCookies();
        driver.set(chromeDriver);
    }

    @After
    public void tearDown(){
        final var chromeDriver = driver.get();
        if(chromeDriver != null){
            chromeDriver.quit();
            driver.remove();
        }
    }
}
