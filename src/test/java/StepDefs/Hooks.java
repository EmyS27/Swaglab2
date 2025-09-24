package StepDefs;

import Pages.Browser;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.testng.annotations.Test;

public class Hooks {
    @Before
    public void setUp(){
        Browser.openBrowser("https://www.saucedemo.com/v1/");
    }

    @After
public void tearDown(){
        Browser.CloseBrowser();
    }

}
