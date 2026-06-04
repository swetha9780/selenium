package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class dropdowm {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        //WebElement country=driver.findElement(By.xpath("//select[@class='form-control']"));
        //Select sel=new Select(country);
        //sel.selectByVisibleText("Canada");
        //List<WebElement> options=sel.getOptions();
        //for(int i=0;i< options.size();i++){
         //   System.out.println(options.get(i).getText());
        //}
        //Select sl=new Select(country);
        //sl.selectByIndex(4);
        Actions actions=new Actions(driver);
        WebElement source=driver.findElement(By.cssSelector("#draggable"));
        WebElement target=driver.findElement(By.cssSelector("#droppable"));
        actions.dragAndDrop(source, target);
        actions.perform();

    }
}
