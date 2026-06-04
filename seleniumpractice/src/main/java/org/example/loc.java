package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class loc {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.findElement(By.id("name")).sendKeys("Swetha");
        Thread.sleep(1000);
        driver.findElement(By.id("email")).sendKeys("2345145");
        Thread.sleep(1000);
        driver.findElement(By.linkText("Hidden Elements & AJAX")).click();
        Thread.sleep(1000);
        driver.findElement(By.partialLinkText("Download")).click();
        Thread.sleep(1000);

    }
}
