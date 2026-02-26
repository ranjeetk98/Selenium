package parallel.threadLocal.DriverFactory;


import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.sql.Driver;
import java.time.Duration;



public class BaseTest {

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser){
        DriverFactory.initDriver(browser);
        DriverFactory.getDriver().manage().window().maximize();
        DriverFactory.getDriver().get("https://makemytrip.com");

    }

    protected WebDriver getDriver() {

        return DriverFactory.getDriver();
    }

    @AfterMethod
    public void tearDown(){

        DriverFactory.quitDriver();
    }

}

