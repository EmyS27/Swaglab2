package StepDefs;

import Pages.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class SDefFinish {
LoginPage loginPage;
    @BeforeMethod
    public void precondition() {
        Browser.openBrowser("https://www.saucedemo.com/v1/");
    }

    @Test
    public void validLogin() throws InterruptedException {
        // Valid Login
        LoginPage loginPage = new LoginPage();
        this.loginPage = loginPage;
        loginPage.userF("standard_user");
        loginPage.passwordF("secret_sauce");
        loginPage.loginF();
        Thread.sleep(5000);
    }

        // InValid Login
        @Test
        public void InvalidLogin1() throws InterruptedException {

            loginPage.userF("standarser");
            loginPage.passwordF("secret_sauce");
            loginPage.loginF();
            Thread.sleep(5000);
        }
        @Test
        public void InvalidLogin2() throws InterruptedException {

            loginPage.userF("standard_user");
            loginPage.passwordF("secr_sauce");
            loginPage.loginF();
            Thread.sleep(5000);
        }
        @Test
        public void InvalidLogin3() throws InterruptedException {

            loginPage.userF("standarder");
            loginPage.passwordF("secret_se");
            loginPage.loginF();
            Thread.sleep(5000);
        }
        @Test
        public void pruduct() throws InterruptedException {
            // Selección de producto
            LoginPage loginPage = new LoginPage();
            this.loginPage = loginPage;
            loginPage.userF("standard_user");
            loginPage.passwordF("secret_sauce");
            loginPage.loginF();
            Thread.sleep(5000);

            ProductsPage product1 = new ProductsPage();
            product1.addToCart();
            product1.clickOnCart();
        }
        @Test
        // Carrito
    public void cart() throws InterruptedException {
            LoginPage loginPage = new LoginPage();
            this.loginPage = loginPage;
            loginPage.userF("standard_user");
            loginPage.passwordF("secret_sauce");
            loginPage.loginF();
            Thread.sleep(5000);

            ProductsPage product1 = new ProductsPage();
            product1.addToCart();
            product1.clickOnCart();

        CartPage cart1 = new CartPage();
        cart1.checky();
    }
    @Test
        // Checkout
    public void checkout() throws InterruptedException {

        LoginPage loginPage = new LoginPage();
        this.loginPage = loginPage;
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
@Test
        // Final
    public void finish() throws InterruptedException {
    LoginPage loginPage = new LoginPage();
    this.loginPage = loginPage;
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

    FinishPage finishPage = new FinishPage();
        finishPage.finishButton();
    }

    @AfterMethod
    public void finishTest() {
        Browser.driver.quit();
    }
}
