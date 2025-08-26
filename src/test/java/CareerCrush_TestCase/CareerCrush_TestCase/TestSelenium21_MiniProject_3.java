package CareerCrush_TestCase.CareerCrush_TestCase;

import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TestSelenium21_MiniProject_3 {


    @Owner("Pramod")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that with valid email, pass, appointment page is loaded")
    @Test
    public void test_katalon_login() throws InterruptedException {

        WebDriver driver = new EdgeDriver();
        driver.get("https://test.careercrush.in/login?role=recruiter");
        driver.manage().window().maximize();

//

        List<WebElement> username_input_box_xpath_placeholder = driver.findElements(By.xpath("//input[@placeholder='Email']"));
        username_input_box_xpath_placeholder.get(1).sendKeys("saikumarrr03@gmail.com");

        List<WebElement> password_input_box = driver.findElements(By.xpath("//input[@placeholder='Password']"));
        password_input_box.get(2).sendKeys("12345");

        WebElement button_submit = driver.findElement(By.tagName("button"));
        button_submit.click();




        WebElement login_input_box = driver.findElement(By.xpath("//button[@id=\"btn-login\"]"));
        login_input_box.click();

        Thread.sleep(3000);





        driver.quit();







    }



}
