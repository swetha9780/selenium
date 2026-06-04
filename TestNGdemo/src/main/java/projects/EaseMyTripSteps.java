package projects;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class EaseMyTripSteps {

    WebDriver driver;
    WebDriverWait wait;
    int finalCount;

    @Given("user launches EaseMyTrip hotel page")
    public void launchWebsite() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.easemytrip.com/hotels/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("user closes the popup if present")
    public void closePopup() {

        try {
            WebElement popup = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(@class,'close')]")
                    )
            );
            popup.click();
        } catch (Exception e) {
            System.out.println("✅ No popup");
        }
    }

    @And("user opens room and guest dropdown")
    public void openRoomGuest() throws InterruptedException {

        WebElement roomGuest = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'roomGuests')]")
                )
        );

        roomGuest.click();

        Thread.sleep(1000);
    }

    @And("user increases adult count to maximum")
    public void increaseAdults() throws InterruptedException {

        WebElement plusBtn = driver.findElement(By.id("Adults_room_1_1_plus"));
        WebElement countElement = driver.findElement(By.id("Adults_room_1_1"));

        int previous = Integer.parseInt(countElement.getText());
        int current;

        while (true) {

            plusBtn.click();
            Thread.sleep(500);

            current = Integer.parseInt(countElement.getText());

            if (current == previous) {
                break;
            }

            previous = current;
        }

        finalCount = previous;
    }

    @Then("system should display final adult count")
    public void printFinalCount() {

        System.out.println("✅ Final Adult Count: " + finalCount);

        if (finalCount <= 0) {
            throw new AssertionError("❌ Invalid adult count");
        }

        driver.quit();
    }
}