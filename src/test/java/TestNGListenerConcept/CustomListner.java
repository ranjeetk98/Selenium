package TestNGListenerConcept;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomListner extends Base implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        if(ITestResult.FAILURE == result.getStatus())
        {
            System.out.println("Test Got Failed");
            TakeScrennshot();
        }

    }
}

