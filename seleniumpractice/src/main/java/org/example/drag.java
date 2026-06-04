package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class drag {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
        driver.manage().window().maximize();

        // ✅ Switch to iframe
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

        // ✅ Click on image (this acts as zoom interaction)
        driver.findElement(By.xpath("//li/img")).click();
        Thread.sleep(5000);

        // ✅ Switch back to main page (optional)
        driver.switchTo().defaultContent();
    }
}