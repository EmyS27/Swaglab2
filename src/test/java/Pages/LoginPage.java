package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
//import class Pages.Browser;

public class LoginPage {
   public WebDriver Driver= Browser.driver;


    private WebElement username = Driver.findElement(By.xpath("//input[@placeholder=\"Username\"]"));
    private WebElement password = Driver.findElement(By.xpath("//input[@placeholder=\"Password\"]"));
    private WebElement login = Driver.findElement(By.id("login-button"));

    public void userF(String user){
        username.sendKeys(user);
    }

    public void passwordF(String pass){
        password.sendKeys(pass);
    }

    public void loginF(){
        login.click();
    }
}
