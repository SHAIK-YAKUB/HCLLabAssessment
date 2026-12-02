
package hclassessment;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Scanner;

public class Credentials {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your GitHub username: ");
        String username = sc.nextLine();

        System.out.print("Enter your GitHub password: ");
        String password = sc.nextLine();

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://github.com/login");

            driver.findElement(By.id("login_field"))
                    .sendKeys(username);

            driver.findElement(By.id("password"))
                    .sendKeys(password);

            System.out.println("Login details entered successfully.");
            System.out.println("Please verify and submit manually.");

        } finally {
            driver.quit();
            sc.close();
        }
    }
}
