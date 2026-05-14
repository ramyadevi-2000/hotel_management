package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    By logo = By.xpath("//h2[contains(text(),'Fork')]");
    By orderButton = By.xpath("//button[contains(text(),'Order')]");
    By learnMoreButton = By.xpath("//button[contains(text(),'Learn More')]");
    By getStartedButton = By.xpath("//button[contains(text(),'Get')]");
    By homeButton = By.xpath("//a[contains(text(),'Home')]");

    private WebElement scrollToElement(By locator) {

        WebElement element =
                wait.until(ExpectedConditions.presenceOfElementLocated(locator));

        js.executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                element);

        wait.until(ExpectedConditions.visibilityOf(element));

        return element;
    }

    public boolean isLogoDisplayed() {

        WebElement element = scrollToElement(logo);

        return element.isDisplayed();
    }

    public void clickOrderButton() {

        WebElement element = scrollToElement(orderButton);

        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void clickLearnMoreButton() {

        WebElement element = scrollToElement(learnMoreButton);

        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void clickGetStartedButton() {

        WebElement element = scrollToElement(getStartedButton);

        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void clickHomeButton() {

        WebElement element = scrollToElement(homeButton);

        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void clickLogo() {

        WebElement element = scrollToElement(logo);

        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
}