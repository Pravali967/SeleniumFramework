package Base;

import org.testng.annotations.*;
import Utils.DriverFactory;

import java.io.FileInputStream;
import java.util.Properties;

public class BaseTest {

    protected Properties prop;

    @BeforeMethod
    public void setup() {

        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ✅ Pass browser name to initDriver
        String browser = prop.getProperty("browser");
        DriverFactory.initDriver(browser);

        DriverFactory.getDriver().get(prop.getProperty("url"));
    }
    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}