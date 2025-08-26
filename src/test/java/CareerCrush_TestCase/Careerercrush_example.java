package CareerCrush_TestCase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Careerercrush_example {


        @Test
        public void test_Method(){


            WebDriver driver = new EdgeDriver();
            driver.get("https://test.careercrush.in/");

            System.out.println(driver.getTitle());
            System.out.println(driver.getCurrentUrl());
            System.out.println(driver.getPageSource());


            driver.quit();

        }
    }

