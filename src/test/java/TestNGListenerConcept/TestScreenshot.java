package TestNGListenerConcept;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomListner.class)
public class TestScreenshot extends  Base{

    @BeforeMethod
    public  void setup(){
        initialize();
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void takeScreenShot1(){
        Assert.assertEquals(true,false);
    }

    @Test
    public void takeScreenShot2(){
        Assert.assertEquals(true,false);
    }


}
