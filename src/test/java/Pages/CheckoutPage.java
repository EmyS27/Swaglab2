package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.sql.Driver;

public class CheckoutPage {
    WebDriver Driver = Browser.driver;


    private WebElement checkOutFname = Driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]"));
    private WebElement checkOutLname = Driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]"));
    private WebElement checkOutZcode = Driver.findElement(By.xpath("//input[@data-test=\"postalCode\"]"));
    private WebElement continueBotton=Driver.findElement(By.xpath("//input[@class=\"btn_primary cart_button\"]"));

    public void CheckoutF(){
        checkOutFname.sendKeys("Coco");
    }
    public void CheckoutL(){
        checkOutLname.sendKeys("Cooo");
    }
    public void CheckoutZ(){
        checkOutZcode.sendKeys("1234");
    }
    public void ContinueBotton(){
        continueBotton.click();
    }
}
