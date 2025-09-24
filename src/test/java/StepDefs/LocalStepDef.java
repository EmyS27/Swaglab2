package StepDefs;

import Pages.Browser;
import Pages.LoginPage;
import Pages.ProductsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class LocalStepDef {
    SoftAssert softAssert= new SoftAssert();
  LoginPage loginPage;
ProductsPage productsPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {

    }
@When("user logs in with username {string} and password {string}")
    public void user_login(String user, String pass) throws InterruptedException {
    LoginPage loginPage = new LoginPage();
    loginPage.userF(user);
    loginPage.passwordF(pass);
    loginPage.loginF();
    Thread.sleep(5000);
}

//@Then("user should see an error message{string}")
//
//    public void user_should_see_error_message(String expectedMessage) {
//        String ActualMessage=Browser.driver.findElement(By.xpath("//h3[@data-test=\"error\"]")).getText();
//       //Assert.assertEquals(ActualMessage,expectedMessage);
//    SoftAssert softAssert=new SoftAssert();
//    softAssert.assertEquals(ActualMessage,expectedMessage);
//}
@Then("user should be directed to the product page.")
public void user_should_be_redirected_to_the_product_page(){
       String Actual= Browser.driver.getCurrentUrl();
       String Expected ="https://www.saucedemo.com/v1/inventory.html";
      // Assert.assertTrue(Actual.equals(Expected),"user didn´t login ");

 softAssert.assertEquals(Actual, Expected, "user didn´t login ");
}

@And ("user adds product to cart")
        public void user_adds_products_to_cart() {
    productsPage = new ProductsPage();
    productsPage.addToCart();
    System.out.println("Step Passed");
}
@Then("user goes to cart")
public void user_goes_to_cart() throws InterruptedException {
    Thread.sleep(1000);
    productsPage.clickOnCart();
    String actualUrl= Browser.driver.getCurrentUrl();
    String expectedUrl= "https://www.saucedemo.com/v1/cart.html";
    softAssert.assertEquals(actualUrl,expectedUrl, "Step failed");
    System.out.println("Checked cart page");
    softAssert.assertAll();
}

}