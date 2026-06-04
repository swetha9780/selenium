package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertdemo {

    public static void main(String[] args) {

        WebDriver driver = null;   //  declare outside try

        try {
            // 1. Launch Browser
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Load local HTML file
            driver.get("https://testautomationpractice.blogspot.com/");

            /***************** SIMPLE ALERT *****************/
            driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
            Thread.sleep(5000);
            Alert simpleAlert = driver.switchTo().alert();
            System.out.println("Simple Alert Text: " + simpleAlert.getText());
            simpleAlert.accept();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
