package stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.HomePage;
import utils.Driverfactory;

public class HomeSteps {

    WebDriver driver;
    HomePage homePage;

    @Given("User launches the application")
    public void user_launches_the_application() {

        driver = Driverfactory.driver;
        homePage = new HomePage(driver);
    }

    @Then("Logo should be visible")
    public void logo_should_be_visible() {

        Assert.assertTrue(homePage.isLogoDisplayed());
    }

    @When("User clicks order button")
    public void user_clicks_order_button() {

        homePage.clickOrderButton();
    }

    @Then("User should navigate to login page")
    public void user_should_navigate_to_login_page() {

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("login"));
    }

    @When("User clicks Learn More button")
    public void user_clicks_learn_more_button() {

        homePage.clickLearnMoreButton();
    }

    @Then("User should navigate to About Us page")
    public void user_should_navigate_to_about_us_page() {

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("about"));
    }

    @When("User clicks Get Started button")
    public void user_clicks_get_started_button() {

        homePage.clickGetStartedButton();
    }
}