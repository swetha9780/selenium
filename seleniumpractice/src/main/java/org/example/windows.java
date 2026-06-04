package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class windows {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.opencart.com/");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getPageSource());
        System.out.println(driver.getCurrentUrl());
        driver.findElement(By.xpath("//a[text()='Start now']")).click();
        Set<String> win=driver.getWindowHandles();
        System.out.println(win);
        driver.close();
    }
}
