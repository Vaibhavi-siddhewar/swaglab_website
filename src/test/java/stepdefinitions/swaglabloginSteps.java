package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class swaglabloginSteps {

    WebDriver driver;

    @Given("launch swaglab website")
    public void launch_swaglab_website() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @When("enter username as {string} and password as {string}")
    public void enter_username_as_and_password_as(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    @Then("swaglab login should be successfull")
    public void swaglab_login_should_be_successfull() {
        System.out.println("Login Successful");
    }
}