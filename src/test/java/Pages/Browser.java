package Pages;

import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser {
public static WebDriver driver;

static public void openBrowser(String url){
   driver=new ChromeDriver();
    driver.get(url);

}

static public void CloseBrowser(){
    driver.quit();
}

}
