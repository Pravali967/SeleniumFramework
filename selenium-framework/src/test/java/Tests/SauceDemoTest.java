package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import Listeners.TestListener;
import Pages.*;
import Utils.*;

@Listeners(TestListener.class)

public class SauceDemoTest extends BaseTest {

    @DataProvider(name = "data")
    public Object[][] getData() {
        return ExcelUtil.getData("src/test/resources/testdata.xlsx", "Sheet1");
    }

    @Test(dataProvider = "data")
    public void loginTest(String username, String password) {

        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.login(username, password);

        InventoryPage inv = new InventoryPage(DriverFactory.getDriver());

        Assert.assertTrue(inv.getTitle().contains("Products"));
    }
}