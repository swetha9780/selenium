package org.example;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class javaproj {

    public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        driver.get("https://www.bing.com");


        WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.name("q"))
        );
        searchBox.sendKeys("Cognizant", Keys.ENTER);


        WebElement resultCount = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(@class,'sb_count')]")
                )
        );
        System.out.println("Result count: " + resultCount.getText());


        List<WebElement> results = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//li[contains(@class,'b_algo')]//h2/a")
                )
        );

        results.get(0).click();


    }
}