package bitcoin;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class sele {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://onecompiler.com/java");

        WebElement runButton = driver.findElement(By.xpath("//button[contains(text(),'RUN')]"));

        // Get color using JavaScript (avoids OKLAB issue)
        String rgba = (String) ((JavascriptExecutor) driver)
                .executeScript("return window.getComputedStyle(arguments[0]).backgroundColor;", runButton);

        System.out.println("RGBA: " + rgba);

        // Convert RGBA to HEX
        String hex = Color.fromString(rgba).asHex();
        System.out.println("HEX: " + hex);

        // Convert HEX to Color Name
        String colorName = getColorName(hex);
        System.out.println("Color Name: " + colorName);

        driver.quit();
    }

    // Simple mapping method
    public static String getColorName(String hex) {
        switch (hex.toLowerCase()) {
            case "#ff0000":
                return "Red";
            case "#00ff00":
                return "Green";
            case "#0000ff":
                return "Blue";
            case "#ffffff":
                return "White";
            case "#000000":
                return "Black";
            case "#ff3860":
                return "Pink / Crimson";
            default:
                return "Unknown Color";
        }
    }
}