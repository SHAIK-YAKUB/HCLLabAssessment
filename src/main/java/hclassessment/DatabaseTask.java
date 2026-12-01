package hclassessment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DatabaseTask {

    public static void main(String[] args) {

        String dbUrl = "jdbc:mysql://localhost:3306/qadbt";
        String dbUser = "root";
        String dbPassword = "SHAIK@yakoob5";

        String username = "";
        String password = "";

        try {
            // Step 1: Connect to Database
            Connection con = DriverManager.getConnection(
                    dbUrl, dbUser, dbPassword);

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

            // Step 2: Fetch data from database
            String query = "SELECT username, password FROM gitcredentials WHERE name = ? LIMIT 1";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "SHAIK-YAKUB");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                username = rs.getString("username");
                password = rs.getString("password");

                System.out.println("Record fetched successfully!");
                System.out.println("Username: " + username);
                System.out.println("Password: ********");
            } else {
                System.out.println("No record found!");
                con.close();
                return;
            }

            // Step 3: Close database connection
            rs.close();
            ps.close();
            con.close();

            // Step 4: Open Microsoft Edge using downloaded driver
            System.out.println("Opening Microsoft Edge...");

            System.setProperty(
                    "webdriver.edge.driver",
                    "C:\\Users\\hp\\Downloads\\edgedriver_win64 (1)\\msedgedriver.exe"
            );

            WebDriver driver = new EdgeDriver();

            // Step 5: Open GitHub login page
            driver.get("https://github.com/login");

            // Step 6: Enter username and password
            driver.findElement(By.id("login_field")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(password);

            System.out.println("Username and password entered successfully!");
            System.out.println("Please verify and submit manually.");

        } catch (Exception e) {
            System.out.println("ERROR OCCURRED!");
            e.printStackTrace();
        }
    }
}