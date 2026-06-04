package tests;

import ishahomesproject.display;
import Utils.ExcelUtils;
import Utils.ScreenShotUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ContactPageTest extends display {

    @Test
    public void verifyContactPage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        // ✅ CONSTANT EXPECTED OUTPUT
        final String expectedOutput =
                "Contact page should display a valid email address";

        String actualOutput;

        try {
            WebElement moreDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//li[@id='menu-item-24516']/a[contains(text(),'More')]"))
            );
            moreDropdown.click();

            WebElement contactUs = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//li[@id='menu-item-24517']/a[contains(text(),'Contact Us')]"))
            );
            contactUs.click();

            System.out.println("Navigated to Contact Us page successfully");

            WebElement mailElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("a[href^='mailto:']"))
            );

            String email = mailElement.getAttribute("href")
                    .replace("mailto:", "")
                    .trim();

            WebElement inquiriesSection = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.cssSelector("div.elementor-element-62c17e57"))
            );

            // Scroll into view
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", inquiriesSection);

            System.out.println("Contact Email: " + email);

            Assert.assertTrue(email.contains("@"), "Invalid email found!");

            // ✅ ACTUAL OUTPUT IF PASS
            actualOutput = "Email displayed = " + email;

            ScreenShotUtils.captureScreenshot(driver, "ContactPage");

            // ✅ WRITE EXCEL (PASS)
            ExcelUtils.writeResult(
                    "ContactPageTest",
                    expectedOutput,
                    actualOutput,
                    "PASS"
            );

        } catch (Exception e) {

            // ✅ ACTUAL OUTPUT IF FAIL
            actualOutput =
                    "Valid contact email was not displayed. Reason: " + e.getMessage();

            ScreenShotUtils.captureScreenshot(driver, "ContactPage_Fail");

            // ✅ WRITE EXCEL (FAIL)
            ExcelUtils.writeResult(
                    "ContactPageTest",
                    expectedOutput,
                    actualOutput,
                    "FAIL"
            );

            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}