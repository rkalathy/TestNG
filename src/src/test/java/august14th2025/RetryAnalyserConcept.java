package august14th2025;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyserConcept implements IRetryAnalyzer {

    int counter = 0;
    int maxCounter = 3;

    @Override
    public boolean retry(ITestResult iTestResult) {
        if (counter < maxCounter) {
            if (iTestResult.getStatus() == ITestResult.FAILURE) {
                counter++;
                return true; // Retry test
            }
        }
        return false; // No more retries
    }
}