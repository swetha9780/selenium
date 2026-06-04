package tests;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class trip {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            // ✅ Open TripAdvisor
            driver.get("https://www.tripadvisor.in");

            // ✅ Close popup if present
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@aria-label,'Dismiss')]"))).click();
            } catch (Exception ignored) {}

            // ✅ Search Nairobi
            WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@type='search']")));
            search.sendKeys("Nairobi");

            // ✅ Click Hotels
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[text()='Hotels']/ancestor::a"))).click();

            // ✅ Wait for Hotels page
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

            // ============================
            // ✅ DATE SELECTION (TODAY → +5 DAYS)
            // ============================

            WebElement dateBox = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(text(),'Dates')]")));
            dateBox.click();

            // Wait calendar
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@role='gridcell']")));

            // Get all available dates
            List<WebElement> dates = driver.findElements(
                    By.xpath("//div[@role='gridcell' and not(contains(@class,'disabled'))]"));

            // ✅ Select TODAY
            dates.get(0).click();

            // ✅ Select +5 days
            dates.get(5).click();

            // ============================
            // ✅ GUEST SELECTION (4 ADULTS)
            // ============================

            WebElement guestBox = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(text(),'Rooms/Guests')]")));
            guestBox.click();

            // Increase Adults to 4 (default = 1)
            List<WebElement> buttons = driver.findElements(By.xpath("//button"));

            for (WebElement btn : buttons) {

                String text = btn.getText();
                String aria = btn.getAttribute("aria-label");

                if ((text.contains("+")) ||
                        (aria != null && aria.toLowerCase().contains("adult"))) {

                    btn.click();
                    btn.click();
                    btn.click(); // 1 → 4
                    break;
                }
            }

            // ✅ Click Update
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Update')]"))).click();

            // ============================
            // ✅ CLICK SEARCH
            // ============================

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Search')]"))).click();

            // ============================
            // ✅ EXTRACT HOTELS
            // ============================

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3")));

            List<WebElement> hotelNames = driver.findElements(By.xpath("//h3"));
            List<WebElement> hotelPrices = driver.findElements(
                    By.xpath("//span[contains(text(),'₹')]"));

            System.out.println("\n✅ TOP 5 HOTELS:\n");

            for (int i = 0; i < Math.min(5, hotelNames.size()); i++) {

                String name = hotelNames.get(i).getText();

                String priceText = (i < hotelPrices.size()) ?
                        hotelPrices.get(i).getText() : "0";

                int price = extractPrice(priceText);
                int total = price * 5;

                System.out.println((i + 1) + ". " + name);
                System.out.println("   Per Night: " + price);
                System.out.println("   Total (5 Days): " + total);
                System.out.println("--------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // driver.quit();
    }

    // ✅ EXTRACT NUMERIC PRICE
    public static int extractPrice(String text) {
        String num = text.replaceAll("[^0-9]", "");
        return num.isEmpty() ? 0 : Integer.parseInt(num);
    }
}