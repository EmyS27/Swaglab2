package StepDefs;

import Pages.*;
import org.openqa.selenium.WebDriver;

public class SDefCheckout {
    public static void main(String[] args) throws InterruptedException {
//        WebDriver Driver = Browser.driver;

        Browser.openBrowser("https://www.saucedemo.com/v1/");

        LoginPage loginPage = new LoginPage();
        loginPage.userF("standard_user");
        loginPage.passwordF("secret_sauce");
        loginPage.loginF();

        Thread.sleep(5000);

        ProductsPage product1 = new ProductsPage();
        product1.addToCart();
        product1.clickOnCart();

        CartPage cart1 = new CartPage();
        cart1.checky();

        CheckoutPage checkOutA = new CheckoutPage();

        checkOutA.CheckoutF();
        checkOutA.CheckoutL();
        checkOutA.CheckoutZ();
        checkOutA.ContinueBotton();
    }
}
