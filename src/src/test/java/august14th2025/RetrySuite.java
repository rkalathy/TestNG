package august14th2025;

import org.testng.annotations.Test;

public class RetrySuite {

    int counter = 0;

    //retryAnalyser --> We will specify in which class the logic is present
    @Test(description = "Understanding Retry Concepts", priority = 1, retryAnalyzer = RetryAnalyserConcept.class)
    public void retryAnalyser() {
        counter++;

        if (counter != 2)
            throw new RuntimeException("Failing Test Case");
    }
}
