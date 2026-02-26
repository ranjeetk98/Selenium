package hackerEarth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

import java.util.List;

public class HackerEarthTest extends Base{


    @Test
    public void HackerEarthTest(){
        HackerEarthPage page = new HackerEarthPage(driver);
        String title = page.GetTitle();
        List<String> ls = page.GetHeading();
        page.Product();


    }


}
