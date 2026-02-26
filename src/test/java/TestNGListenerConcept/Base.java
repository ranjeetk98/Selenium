package TestNGListenerConcept;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Base {
    static WebDriver driver;

    public static void initialize(){

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://google.com");
    }

    public void TakeScrennshot()  {

        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
       try {
           FileUtils.copyFile(src, new File("C:\\Users\\vruks\\IdeaProjects\\Seleniium_Demo\\screenshot_\\"+this.getClass().getName()+"_.jpg"));
           }
       catch(IOException e)
          {
           e.printStackTrace();
          }
       }

}


