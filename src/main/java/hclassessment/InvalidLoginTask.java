package hclassessment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;

public class InvalidLoginTask {

    public static void main(String[] args) {

        System.setProperty(
                "webdriver.edge.driver",
                "C:\\Users\\hp\\Downloads\\edgedriver_win64 (1)\\msedgedriver.exe"
        );

        WebDriver driver = new EdgeDriver();

        try {

            driver.manage().window().maximize();

            // Open login page
            driver.get("https://the-internet.herokuapp.com/login");

            // Enter invalid username
            driver.findElement(By.id("username")).sendKeys("wronguser");

            // Enter invalid password
            driver.findElement(By.id("password")).sendKeys("wrongpassword");

            // Click login button
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // Read error message
            String message = driver.findElement(By.id("flash")).getText();

            System.out.println("Login Message: " + message);

            // Verify invalid credentials
            if (message.contains("Your username is invalid")) {

                System.out.println("Invalid credentials handled successfully!");

            } else {

                System.out.println("Invalid login test failed!");
            }

            // Capture screenshot
            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File("InvalidLoginScreenshot.png");

            org.apache.commons.io.FileUtils.copyFile(
                    screenshot,
                    destination
            );

            System.out.println("Screenshot captured successfully!");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            // Close browser
            driver.quit();
        }
    }
}