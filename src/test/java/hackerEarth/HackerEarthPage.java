package hackerEarth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

public class HackerEarthPage {

    private WebDriver driver;

    public HackerEarthPage(WebDriver driver){
        this.driver = driver;
    }

    public String GetTitle(){
        driver.get("https://projects.hackerearth.com/p3/index.html#/");
        String title = driver.getTitle();
        System.out.println(title);
        return title;
    }

    public List<String> GetHeading() {
        WebElement element = driver.findElement(By.tagName("h1"));
        String text = element.getText();
        System.out.println(text);
        driver.findElement(By.linkText("Shop Now")).click();
        String currentUrl = driver.getCurrentUrl();
        String header = driver.findElement(By.tagName("h2")).getText();
        return Arrays.asList(header,currentUrl);
    }

    public void Product(){
        driver.findElement(By.xpath("//*[@placeholder='Search products...']")).sendKeys("Women Summer Dress");
        String product = driver.findElement(By.xpath("//*[@placeholder='Search products...']")).getText();
        driver.findElement(By.xpath("//*[@placeholder='Search products...']")).click();
        System.out.println(product);
    }
}
