package tests;

import ishahomesproject.display;
import Utils.ExcelUtils;
import Utils.ScreenShotUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.*;

public class completedprojects extends display {

    @Test
    public void verifyCompletedProjects() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // ✅ CONSTANT EXPECTED OUTPUT
        final String expectedOutput =
                "Completed projects count should be greater than 0 and first 5 project names should be displayed";

        String actualOutput; // ✅ Will differ for PASS / FAIL

        try {
            WebElement completedProjects = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("a[href*='completed-projects']"))
            );
            completedProjects.click();

            // Wait for at least one project
            WebElement firstProject = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[@id='module_properties']//h2[@class='item-title mb-2 ']/a"))
            );

            // Scroll into view
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", firstProject);

            Thread.sleep(2000);

            // Collect all projects
            List<WebElement> projects = driver.findElements(
                    By.xpath("//*[@id='module_properties']//h2[@class='item-title mb-2 ']/a")
            );

            Set<String> uniqueProjects = new LinkedHashSet<>();
            for (WebElement project : projects) {
                String name = project.getText().trim();
                if (!name.isEmpty()) {
                    uniqueProjects.add(name);
                }
            }

            int count = uniqueProjects.size();
            Assert.assertTrue(count > 0, "No projects found!");

            // Get first 5 project names
            List<String> firstFiveProjects =
                    new ArrayList<>(uniqueProjects).subList(0, Math.min(5, count));

            // ✅ ACTUAL OUTPUT IF PASS
            actualOutput =
                    "Count = " + count + ", First 5 Projects = " + firstFiveProjects;

            System.out.println(actualOutput);

            ScreenShotUtils.captureScreenshot(driver, "CompletedProjects");

            // ✅ WRITE TO EXCEL (PASS)
            ExcelUtils.writeResult(
                    "CompletedProjectsTest",
                    expectedOutput,
                    actualOutput,
                    "PASS"
            );

        } catch (Exception e) {

            // ✅ ACTUAL OUTPUT IF FAIL
            actualOutput =
                    "Completed projects were not displayed. Reason: " + e.getMessage();

            ScreenShotUtils.captureScreenshot(driver, "CompletedProjects_Fail");

            // ✅ WRITE TO EXCEL (FAIL)
            ExcelUtils.writeResult(
                    "CompletedProjectsTest",
                    expectedOutput,
                    actualOutput,
                    "FAIL"
            );

            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}