package hclassessment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;

public class ScreenshotTask {

    public static void main(String[] args) throws IOException {

        // Set EdgeDriver path
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\hp\\Downloads\\edgedriver_win64 (1)\\msedgedriver.exe");

        // Launch Microsoft Edge
        WebDriver driver = new EdgeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Take screenshot
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        File source = screenshot.getScreenshotAs(OutputType.FILE);

        // Save screenshot
        File destination = new File("GoogleScreenshot.png");

        org.apache.commons.io.FileUtils.copyFile(source, destination);

        System.out.println("Screenshot captured successfully!");

        // Close browser
        driver.quit();
    }
}