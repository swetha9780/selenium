package tests;

import ishahomesproject.display;
import Utils.ExcelUtils;
import Utils.ScreenShotUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Enquirypage extends display {

    @Test
    public void verifyEnquireSection() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ✅ CONSTANT EXPECTED OUTPUT
        final String expectedOutput =
                "Enquire section should be visible on the home page";

        String actualOutput;

        try {
            // Navigate back to home page
            driver.navigate().to("https://ishahomes.com/");

            // Wait for the Enquire section to be present
            WebElement enquireSection = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("enquire"))
            );

            // Scroll into view so the section is visible
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", enquireSection);

            Thread.sleep(5000);

            // Check visibility
            if (enquireSection.isDisplayed()) {
                System.out.println("Enquire section is displayed on the page.");
                actualOutput = "Enquire section is displayed successfully";
            } else {
                actualOutput = "Enquire section is not visible";
            }

            Assert.assertTrue(enquireSection.isDisplayed(),
                    "Enquire section not visible");

            // Capture screenshot
            ScreenShotUtils.captureScreenshot(driver, "EnquirePage");

            // ✅ WRITE EXCEL (PASS)
            ExcelUtils.writeResult(
                    "EnquirePageTest",
                    expectedOutput,
                    actualOutput,
                    "PASS"
            );

        } catch (Exception e) {

            // ✅ ACTUAL OUTPUT IF FAIL
            actualOutput =
                    "Enquire section was not displayed. Reason: " + e.getMessage();

            ScreenShotUtils.captureScreenshot(driver, "EnquirePage_Fail");

            // ✅ WRITE EXCEL (FAIL)
            ExcelUtils.writeResult(
                    "EnquirePageTest",
                    expectedOutput,
                    actualOutput,
                    "FAIL"
            );

            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}