package grdsaucedemo.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import grdsaucedemo.page.saucedemo.LoginPage;
import grdsaucedemo.page.saucedemo.ShoppingPage;

public class ShoppingProductsSteps {
    private final LoginPage loginPage = new LoginPage();
    private final ShoppingPage shoppingPage = new ShoppingPage();

    @Given("Navigate to shopping products page")
    public void navigateShoppingProducts(){
        loginPage.goToLoginPage();
        loginPage.waitPageToLoad();
        loginPage.login("standard_user", "secret_sauce");
        shoppingPage.waitPageToLoad();
    }

    @Then("Verify the principal elements in the page")
    public void verifyUIShoppingProductsPage(){
        shoppingPage.verifyPage();
    }
}
