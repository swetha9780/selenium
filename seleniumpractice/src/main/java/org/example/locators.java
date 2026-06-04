package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class locators {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        driver.findElement(By.id("name")).sendKeys("Swetha");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("#phone")).sendKeys("949028219");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector(".input-field")).sendKeys("Good");
        Thread.sleep(1000);
        driver.findElement(By.linkText("Hidden Elements & AJAX")).click();
        Thread.sleep(1000);
        driver.navigate().back();

        List<WebElement> link = driver.findElements(By.tagName("tbody"));
        System.out.println(link.size());
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@name='input3']")).sendKeys("google");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[contains(@id,'iki')]")).sendKeys("lenovo");
        Thread.sleep(1000);

        driver.findElement(By.xpath("//input[starts-with(@id,'field2')]")).sendKeys("array");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@value='male']")).click();
        Thread.sleep(1000);
        List<WebElement> chkbox = driver.findElements(By.cssSelector("input.form-check-input[type='checkbox']"));
        for (int i=0;i<chkbox.size();i++) {
            if (i==1||i==5)
            {
                chkbox.get(i).click();
            }
        }
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("option[value='canada']")).click();
        driver.findElement(By.xpath("//img[@alt='Planning the ascent']")).click();
    }
}