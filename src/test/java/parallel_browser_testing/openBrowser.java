package parallel_browser_testing;


import com.beust.jcommander.Parameter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class openBrowser {


    @BeforeMethod
    @Parameters("browser")
    public void initialize(String browser){
        CreateDriver.getInstance().setDriver(browser);
        System.out.println("Before Test Thread Number Is " + Thread.currentThread().getId());
    }

    @Test
    public void launchBrowser(){

        WebDriver driver = CreateDriver.getInstance().getDriver();
        driver.get("https://www.makemytrip.com");
        System.out.println("Test Thread Number Is " + Thread.currentThread().getId());
        driver.close();

    }

    @AfterMethod
    public void tearDown(){

//        CreateDriver.getInstance().getDriver().close();
//        System.out.println("After Test Thread Number Is " + Thread.currentThread().getId());
    }

}
