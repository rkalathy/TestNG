package august13th2025;

import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

// -----------------------------
// Sample Test Class
// -----------------------------
public class SampleTestCase1 {

    // 1️⃣ Basic Test
    @Test
    public void basicTestExample() {
        System.out.println("This is a basic test case with no special settings.");
    }

    // 2️⃣ Priority & Description
    @Test(priority = 1, description = "Runs first because of priority = 1")
    public void priorityTestExample() {
        System.out.println("This test runs before tests with higher priority numbers.");
    }

    // 3️⃣ Enable/Disable a Test
    @Test(enabled = false, description = "This test is disabled and will not run.")
    public void disabledTestExample() {
        System.out.println("You will never see this message because the test is disabled.");
    }

    // 4️⃣ Dependency Between Tests
    @Test
    public void loginTest() {
        System.out.println("Login Test Executed.");
        Assert.assertTrue(true); // Simulate login success
    }

    @Test(dependsOnMethods = "loginTest")
    public void dashboardTest() {
        System.out.println("Dashboard Test Executed (Runs only if loginTest passes).");
    }

    // 5️⃣ Expected Exception Handling
    @Test(expectedExceptions = ArithmeticException.class)
    public void exceptionTestExample() {
        System.out.println("This test expects an ArithmeticException.");
        int result = 10 / 0; // Will cause ArithmeticException
    }

    // 6️⃣ Timeout in Test
    @Test(timeOut = 2000) // Test must finish within 2 seconds
    public void timeoutTestExample() throws InterruptedException {
        System.out.println("This test has a timeout of 2 seconds.");
        Thread.sleep(1000); // Sleeps 1 sec -> passes
    }

    // 7️⃣ Invocation Count (Run multiple times)
    @Test(invocationCount = 3, description = "Runs this test 3 times.")
    public void multipleRunTestExample() {
        System.out.println("Running this test multiple times.");
    }

    // 8️⃣ Retry Analyzer Example
    @Test(retryAnalyzer = RetryAnalyserConcept.class)
    public void retryTestExample() {
        System.out.println("This test will fail and retry automatically.");
        Assert.fail("Failing intentionally to trigger retry.");
    }
}
