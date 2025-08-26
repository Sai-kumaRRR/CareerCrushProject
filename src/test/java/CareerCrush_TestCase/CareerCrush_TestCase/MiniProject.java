package CareerCrush_TestCase.CareerCrush_TestCase;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MiniProject extends CommonToAll{


    @Description("open the url")
    @Test
    public void test_selenium01() throws Exception{

        WebDriver driver = new EdgeDriver();
        openBrowser(driver ,"https://test.careercrush.in/");

        if(driver.getPageSource().contains("Welcome !!")){
            System.out.println("Test case passed!");
            Assert.assertTrue(true);


        }else{
            Assert.fail("CareerCrush service not visible ");

        }
        closeBrowser(driver);
    }

}
