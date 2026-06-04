package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class EaseMyTrip {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.easemytrip.com/hotels/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ✅ Handle popup (if exists)
        try {
            WebElement popup = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(@class,'close')]")
                    )
            );
            popup.click();
        } catch (Exception e) {
            System.out.println("No popup");
        }

        // ✅ Open Rooms & Guests dropdown
        WebElement roomGuest = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'roomGuests')]")
                )
        );
        roomGuest.click();

        Thread.sleep(1000);

        // ✅ Use ID (from your DOM screenshot)
        WebElement plusBtn = driver.findElement(By.id("Adults_room_1_1_plus"));
        WebElement countElement = driver.findElement(By.id("Adults_room_1_1"));

        int previous = Integer.parseInt(countElement.getText());
        int current;

        // ✅ Loop until value stops increasing
        while (true) {

            plusBtn.click();
            Thread.sleep(500);

            current = Integer.parseInt(countElement.getText());

            if (current == previous) {
                break; // ✅ max reached
            }

            previous = current;
        }

        // ✅ Final count only
        System.out.println("✅ Final Adult Count: " + previous);

        driver.quit();
    }
}