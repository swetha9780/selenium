package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;
import java.util.List;
public class google {

    public static void main(String[] args)
    {
        WebDriver driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https:www.bing.com");
        driver.findElement(By.id("sb_form_q")).sendKeys("Cognizant", Keys.ENTER);


    }
}
