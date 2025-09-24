package StepDefs;

import Pages.*;
import StepDefs.SDefLogin;
import Pages.LoginPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class SDefproducts {
    public static void main(String[] args) throws InterruptedException {
//         WebDriver Driver=Browser.driver;

        Browser.openBrowser("https://www.saucedemo.com/v1/");

//        LoginPage loginPage = new LoginPage();
//        loginPage.userF();
//        loginPage.passwordF();
//        loginPage.loginF();

        Thread.sleep(5000);

        ProductsPage product = new ProductsPage();
        product.addToCart();


        CartPage cart1=new CartPage();
        product.clickOnCart();

    }
}
//        Alert popUp =Browser.driver.switchTo().alert();
//        System.out.println(popUp.getText());
//        popUp.accept();

