package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsPage {
    WebDriver Driver=Browser.driver;


 private WebElement product1= Driver.findElement(By.xpath("//div[@class='inventory_list']//div[1]//div[3]//button[1]"));
    private WebElement cart1 = Driver.findElement(By.cssSelector("#shopping_cart_container > a > svg > path"));

 public void addToCart(){
      product1.click();
  }
    public void clickOnCart() {
        cart1.click();
    }

}
