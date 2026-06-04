package Utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import java.io.File;
import java.nio.file.*;

public class ScreenShotUtils {
    public static void captureScreenshot(WebDriver driver, String fileName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            String shot = "C:\\Users\\2487758\\IdeaProjects\\TestNGdemo\\" + "/screenshots/" + fileName + ".png";
            FileUtils.copyFile(src, new File(shot));
            System.out.println("Screenshot captured: " + fileName);
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }


    }
}