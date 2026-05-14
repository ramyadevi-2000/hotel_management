package hooks;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.Driverfactory;

public class Hooks {

    WebDriver driver;

    @Before
    public void setup() {
        driver = Driverfactory.initDriver();
        driver.get("https://hotel-management-ten-teal.vercel.app");
    }

    @After
    public void tearDown() {

        if(driver != null) {
            driver.quit();
        }
    }
}