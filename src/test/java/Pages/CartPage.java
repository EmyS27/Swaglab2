package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class CartPage {

    WebDriver Driver=Browser.driver;
    private WebElement checkOut = Driver.findElement(By.xpath("//a[@class=\"btn_action checkout_button\"]"));


    public void checky() {
        checkOut.click();
    }
}



