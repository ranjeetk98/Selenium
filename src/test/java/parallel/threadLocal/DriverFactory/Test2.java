package parallel.threadLocal.DriverFactory;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Test2 extends BaseTest {

    LoginPage loginPage;

    @BeforeMethod
    public void setupPage() {
//        loginPage = new LoginPage();
    }

    @Test
    public void loginTest() {
//        loginPage.login("admin", "password");


        System.out.println("Test2 Thread ID: " + Thread.currentThread().getId());
        getDriver().get("https://www.yatra.com");
        System.out.println("Title: " + getDriver().getTitle());



    }


}
