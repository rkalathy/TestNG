package august13th2025;

import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.*;

// -----------------------------
// Main Test Class
// -----------------------------
public class SampleTestCase3 {

    // -----------------------------
    // 1️⃣ Before/After Annotations
    // -----------------------------
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite - Run once before all tests");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite - Run once after all tests");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class - Setup before this class");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class - Cleanup after this class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method - Runs before each test");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method - Runs after each test");
    }

    // -----------------------------
    // 2️⃣ Basic Test
    // -----------------------------
    @Test
    public void basicTest() {
        System.out.println("Basic Test Executed");
    }

    // -----------------------------
    // 3️⃣ Priority Test
    // -----------------------------
    @Test(priority = 1)
    public void priorityOneTest() {
        System.out.println("Priority 1 Test Executed");
    }

    @Test(priority = 2)
    public void priorityTwoTest() {
        System.out.println("Priority 2 Test Executed");
    }

    // -----------------------------
    // 4️⃣ Enabled/Disabled Test
    // -----------------------------
    @Test(enabled = false)
    public void disabledTest() {
        System.out.println("Disabled Test - Will NOT run");
    }

    // -----------------------------
    // 5️⃣ Dependent Tests
    // -----------------------------
    @Test
    public void loginTest() {
        System.out.println("Login Test Executed");
        Assert.assertTrue(true);
    }

    @Test(dependsOnMethods = "loginTest")
    public void dashboardTest() {
        System.out.println("Dashboard Test Executed - Depends on loginTest");
    }

    // -----------------------------
    // 6️⃣ Expected Exception
    // -----------------------------
    @Test(expectedExceptions = ArithmeticException.class)
    public void exceptionTest() {
        System.out.println("Exception Test Executed - Expects ArithmeticException");
        int x = 1 / 0; // Will throw exception
    }

    // -----------------------------
    // 7️⃣ Timeout Test
    // -----------------------------
    @Test(timeOut = 2000)
    public void timeoutTest() throws InterruptedException {
        System.out.println("Timeout Test Executed - Must finish within 2 sec");
        Thread.sleep(1500); // Passes
    }

    // -----------------------------
    // 8️⃣ Invocation Count
    // -----------------------------
    @Test(invocationCount = 3)
    public void repeatedTest() {
        System.out.println("Repeated Test Executed Multiple Times");
    }

    // -----------------------------
    // 9️⃣ Retry Analyzer
    // -----------------------------
    @Test(retryAnalyzer = RetryAnalyserConcept.class)
    public void retryTest() {
        System.out.println("Retry Test Executed - Will fail and retry");
        Assert.fail("Fail intentionally to test retry");
    }

    // -----------------------------
    // 10️⃣ Groups
    // -----------------------------
    @Test(groups = "smoke")
    public void smokeTest1() {
        System.out.println("Smoke Test 1 Executed");
    }

    @Test(groups = "smoke")
    public void smokeTest2() {
        System.out.println("Smoke Test 2 Executed");
    }

    @Test(groups = "regression")
    public void regressionTest1() {
        System.out.println("Regression Test 1 Executed");
    }

    // -----------------------------
    // 11️⃣ DataProvider
    // -----------------------------
    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return new Object[][] {
                {"user1", "pass1"},
                {"user2", "pass2"}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginWithData(String username, String password) {
        System.out.println("Login with user: " + username + " pass: " + password);
    }

    // -----------------------------
    // 12️⃣ Soft Assertions
    // -----------------------------
    @Test
    public void softAssertTest() {
        org.testng.asserts.SoftAssert softAssert = new org.testng.asserts.SoftAssert();
        System.out.println("Soft Assert Test Executed");
        softAssert.assertTrue(false, "First Soft Failure");
        softAssert.assertEquals(1, 2, "Second Soft Failure");
        System.out.println("This line runs even after soft asserts fail");
        softAssert.assertAll(); // Mark test failed if any soft assert failed
    }

    // -----------------------------
    // 13️⃣ Combined Test Example
    // Retry + Timeout + Invocation + Groups + DataProvider
    // -----------------------------
    @Test(
            dataProvider = "loginData",
            retryAnalyzer = RetryAnalyserConcept.class,
            timeOut = 2000,
            invocationCount = 2,
            groups = "regression"
    )
    public void combinedTest(String user, String pass) throws InterruptedException {
        System.out.println("Combined Test: User=" + user + " Pass=" + pass);
        Thread.sleep(500);
        Assert.assertTrue(user.startsWith("user"), "Username must start with 'user'");
    }
}
