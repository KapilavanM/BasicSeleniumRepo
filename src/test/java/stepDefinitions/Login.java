package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
    
    WebDriver driver;
    
    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    @Given("User is on the login page")
    public void userIsOnTheLoginPage() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }
    
    @When("User enters the username {string}")
    public void userEntersTheUsername(String username) {
        WebElement uName = driver.findElement(By.id("username"));
        uName.sendKeys(username);
    }
    
    @And("User enter the password {string}")
    public void userEnterThePassword(String password) {
        WebElement pwd = driver.findElement(By.id("password"));
        pwd.sendKeys(password);
    }
    
    @And("User clicks on Login button")
    public void userClicksOnLoginButton() {
        WebElement submit_btn = driver.findElement(By.id("submit"));
        submit_btn.click();
    }
    
    @Then("User is on the homepage")
    public void userIsOnTheHomepage() {
        String successMsg = driver.findElement(By.xpath("//h1[@class='post-title']")).getText();
        Assert.assertEquals(successMsg, "Logged In Successfully");	
    }
    
    @After
    public void tearDown() {
        driver.quit();
    }
}