package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


    @CucumberOptions(
            features= "src/main/resources/Features",
            glue={"StepDefs"},
            plugin={"io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm"
                   },
            monochrome= true,
            tags= "@Regression"
    )
    public class TestNGRunner extends AbstractTestNGCucumberTests {
}
