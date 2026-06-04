package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Facebook {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/reg/?entry_point=login&next=");
        WebElement username = driver.findElement(By.xpath("//*[@id='_R_1cl2p4jikacppb6amH1_']"));
        username.sendKeys("Isha");
        WebElement lastname = driver.findElement(By.xpath("//*[@id=\"_R_1kl2p4jikacppb6amH1_\"]"));
        lastname.sendKeys("Naik");
        //WebElement Phoneno = driver.findElement(By.xpath("//*[@id=\"_R_6ad8p4jikacppb6amH1_\"]"));
        //Phoneno.sendKeys("7676614609");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //WebElement Gender = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[1]/div/div[1]/div/div/div/div/div[1]/div/div/div/div[1]/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div[2]/div/div/div/div/div/div/div/div[5]/div/div/div/label/div/div/div[2]/div/div/div[1]/div")));
//        WebElement Gender = driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div/div/div/div/div[1]/div/div/div/div[1]/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div[2]/div/div/div/div/div/div/div/div[5]/div/div/div/label/div/div/div[2]/div/div/div[1]/div"));
        //Gender.click();
        //Select select = new Select(Gender);
//        JavascriptExecutor js = (JavascriptExecutor)driver;
//
//        js.executeScript("argument[0].click()");
        // select.selectByIndex(1);

//        WebElement submit = driver.findElement(By.xpath("text()='Submit'"));
//        submit.click();
        //        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));

        driver.findElement(By.cssSelector("svg[starts-with(@class,'x1LLii')]")).click();
        WebElement Phoneno = driver.findElement(By.xpath("//*[@id=\"_R_6ad8p4jikacppb6amH1_\"]"));
        Phoneno.sendKeys("7676614609");


    }
}