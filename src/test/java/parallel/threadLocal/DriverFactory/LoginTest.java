package parallel.threadLocal.DriverFactory;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class LoginTest extends BaseTest {

    LoginPage loginPage;

    @BeforeMethod
    public void setupPage() {
//        loginPage = new LoginPage();
    }

    @Test
    public void loginTest() {
//        loginPage.login("admin", "password");

        System.out.println("LoginTest Thread ID: " + Thread.currentThread().getId());
        System.out.println("Title: " + getDriver().getTitle());

        

    }

    @Test
    public void loginTest2() {
//        loginPage.login("admin", "password");

        System.out.println("LoginTest Thread ID: " + Thread.currentThread().getId());
        System.out.println("Title: " + getDriver().getTitle());



    }


}
