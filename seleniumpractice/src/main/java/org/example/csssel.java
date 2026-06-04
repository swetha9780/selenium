package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class csssel {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.findElement(By.cssSelector("#phone")).sendKeys("123456789");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input[value='female']")).click();
        Thread.sleep(1000);
        driver.findElement(By.cssSelector(".wikipedia-search-input")).sendKeys("google");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input#field2")).sendKeys("meherin");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input[id*='input1']")).sendKeys("1234567");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input[id^='input2']")).sendKeys("123456789");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("input[id$='input3']")).sendKeys("1234567123");
        Thread.sleep(1000);

    }
}