package grdsaucedemo.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import grdsaucedemo.page.saucedemo.LoginPage;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();

    @Given("The user navigate to login page")
    public void navigateToLoginPage(){
        loginPage.goToLoginPage();
    }

    @When("The user fill the credentials {string} with password {string}")
    public void fillInvalidCredentials(String username, String passoword){
        loginPage.login(username, passoword);
    }

    @Then("Show a message {string}")
    public void verifyErrorMessage(String message){
        loginPage.verifyMessageError(message);
    }

    @Then("The user verify that UI contains the correct elements")
    public void verifyUILogin(){
        loginPage.verifyPage();
    }
}
