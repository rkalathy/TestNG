package august14th2025;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

//Here we are writing the logic for how many times do we have re-run the particular test case
public class RetryAnalyserConcept implements IRetryAnalyzer
{

    int counter=0;
    int maxCounter=3;

    @Override
    public boolean retry(ITestResult iTestResult)
    {
        boolean flag=false;
        if(counter<maxCounter){

            if(iTestResult.getStatus()==ITestResult.FAILURE) //Checking whether the test case is failed or not
            {
                counter++;
                flag=true;//Continue retrying the test cases
            }
        }

        return flag;
    }
}
