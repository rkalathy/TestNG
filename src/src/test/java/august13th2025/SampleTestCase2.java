package august13th2025;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTestCase2 {

    // 1️⃣ Basic Test
    @Test
    public void basicTest() {
        System.out.println("Basic test executed.");
    }

    // 2️⃣ Test Priority
    @Test(priority = 1)
    public void firstTest() {
        System.out.println("This test runs first because of priority.");
    }

    @Test(priority = 2)
    public void secondTest() {
        System.out.println("This test runs second because of priority.");
    }

    // 3️⃣ Enable/Disable Test
    @Test(enabled = false)
    public void disabledTest() {
        System.out.println("You will not see this because test is disabled.");
    }

    // 4️⃣ Test Dependency
    @Test
    public void loginTest() {
        System.out.println("Login successful.");
        Assert.assertTrue(true); // Simulate login success
    }

    @Test(dependsOnMethods = "loginTest")
    public void dashboardTest() {
        System.out.println("Dashboard test runs only if loginTest passes.");
    }

    // 5️⃣ Expected Exception Test
    @Test(expectedExceptions = ArithmeticException.class)
    public void exceptionTest() {
        System.out.println("This test expects an exception.");
        int x = 1 / 0; // Will throw ArithmeticException
    }

    // 6️⃣ Timeout Test
    @Test(timeOut = 2000)
    public void timeoutTest() throws InterruptedException {
        System.out.println("This test must finish within 2 seconds.");
        Thread.sleep(1500); // This passes
    }

    // 7️⃣ Invocation Count (multiple runs)
    @Test(invocationCount = 3)
    public void multipleRunTest() {
        System.out.println("This test runs multiple times.");
    }

    // 8️⃣ Retry Analyzer Example

    @Test(retryAnalyzer = RetryAnalyserConcept.class)
    public void retryTest() {
        System.out.println("This test will fail and retry automatically.");
        Assert.fail("Intentional failure to trigger retry.");
    }

    // 9️⃣ Grouping Tests
    @Test(groups = "smoke")
    public void smokeTest1() {
        System.out.println("Smoke Test 1 executed.");
    }

    @Test(groups = "smoke")
    public void smokeTest2() {
        System.out.println("Smoke Test 2 executed.");
    }

    @Test(groups = "regression")
    public void regressionTest1() {
        System.out.println("Regression Test 1 executed.");
    }

    // 10️⃣ Parameterized Test Example
    // Use XML suite to pass parameters
}

