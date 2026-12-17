package grdsaucedemo.page.saucedemo;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import grdsaucedemo.utilities.BasePage;

public class ShoppingPage extends BasePage{
    private final By lblTitleLocator = By.className("title");
    private final By selOrderProductsLocator = By.className("product_sort_container");
    private final By listItemsLocator = By.className("inventory_list");
    
    @Override 
    public void waitPageToLoad(){
        waitPage(lblTitleLocator, this.getClass().getSimpleName());
    }

    @Override 
    public void verifyPage(){
        Assertions.assertAll(
            () -> Assertions.assertTrue(find(lblTitleLocator).isDisplayed()),
            () -> Assertions.assertTrue(find(selOrderProductsLocator).isDisplayed()),
            () -> Assertions.assertTrue(find(listItemsLocator).isDisplayed())
        );
    }

    private By getNameProduct(String name){
        final var xpath = String.format("//div[text()='%s']",name);
        return By.xpath(xpath);
    }
    
    public void selectNameProdcut(String nameProduct){
        find(getNameProduct(nameProduct)).click();
    }
}
