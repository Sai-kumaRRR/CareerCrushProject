package CareerCrush_TestCase;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class TestSelenium01 {

    @Test
    public void test_CarerCrush_loginPage(){
        EdgeDriver edgeDriver = new EdgeDriver();
        edgeDriver.get("https://test.careercrush.in/");
        System.out.println(edgeDriver.getTitle());
    }
}
