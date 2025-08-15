package august13th2025;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyserConcept implements IRetryAnalyzer {

    int counter = 0;
    int maxCounter = 2;

    // Public no-arg constructor
    public RetryAnalyserConcept() {
    }

    @Override
    public boolean retry(ITestResult result) {
        if (counter < maxCounter) {
            counter++;
            System.out.println("Retrying test: " + result.getName() + " | Attempt: " + counter);
            return true;
        }
        return false;
    }
}
