package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FinishPage {

    //

    WebDriver Driver = Browser.driver;

    private WebElement finish= Driver.findElement(By.xpath("//a[@class=\"btn_action cart_button\"]"));

    public void finishButton(){
        finish.click();
    }
}
