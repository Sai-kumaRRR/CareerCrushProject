package CareerCrush_TestCase.CareerCrush_TestCase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosevsQuit {

    public static void main(String[]args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://test.careercrush.in/");

      //  Thread.sleep(5000);
      //  driver.close();


        Thread.sleep(5000);
        driver.quit();





    }
}
