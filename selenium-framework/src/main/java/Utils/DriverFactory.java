package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.File;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {

            try {
                // Try automatic driver setup via WebDriverManager
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());

            } catch (Exception e) {
                System.out.println("WebDriverManager failed, using manual driver path");
                
                // Set manual path (update path if needed)
                String driverPath = "C:" + File.separator + "drivers" + File.separator + "chromedriver.exe";
                System.setProperty("webdriver.chrome.driver", driverPath);
                driver.set(new ChromeDriver());
            }

        } else {
            throw new RuntimeException("Browser not supported: " + browser);
        }

        // Maximize browser window
        getDriver().manage().window().maximize();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        getDriver().quit();
        driver.remove();
    }
}