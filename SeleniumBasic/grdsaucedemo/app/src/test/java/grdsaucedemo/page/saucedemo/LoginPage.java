package grdsaucedemo.page.saucedemo;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

import grdsaucedemo.utilities.BasePage;

public class LoginPage extends BasePage{

    private final By inpUsernameLocator = By.id("user-name");
    private final By inpPasswordLocator = By.id("password");
    private final By btnLoginLocator = By.id("login-button");
    private final By errorLocator = By.cssSelector("h3[data-test='error']");

    @Override 
    public void waitPageToLoad(){
        waitPage(inpUsernameLocator, this.getClass().getSimpleName());
    }

    @Override 
    public void verifyPage(){
        Assertions.assertAll(
            () -> Assertions.assertTrue(find(inpUsernameLocator).isDisplayed()),
            () -> Assertions.assertTrue(find(inpPasswordLocator).isDisplayed()),
            () -> Assertions.assertTrue(find(btnLoginLocator).isDisplayed())
        );
    }

    public void goToLoginPage(){
        goToPage("https://www.saucedemo.com/");
    }

    public void fillUsername(String username){
        find(inpUsernameLocator).sendKeys(username);
    }

    public void fillPassword(String password){
        find(inpPasswordLocator).sendKeys(password);
    }

    public void selectLogin(){
        find(btnLoginLocator).click();
    }

    public void login(String username, String password){
        fillUsername(username);
        fillPassword(password);
        selectLogin();
    }

    public void verifyMessageError(String textErrorExpected){
        Assertions.assertAll(
            () -> Assertions.assertTrue(find(errorLocator).isDisplayed()),
            () -> Assertions.assertEquals(find(errorLocator).getText(),textErrorExpected)
        );
    }


}
