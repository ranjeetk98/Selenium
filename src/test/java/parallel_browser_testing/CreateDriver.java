package parallel_browser_testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import static java.sql.DriverManager.getDriver;

public class CreateDriver {
    private static CreateDriver INSTANCE;
    private WebDriver driver;

    private CreateDriver() {
    }

    public static CreateDriver getInstance() {
        if (INSTANCE == null)
            INSTANCE = new CreateDriver();

        return INSTANCE;
    }

    public void  setDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("no matching found");
        }
    }

       public WebDriver getDriver () {
            return driver;
        }
 }

