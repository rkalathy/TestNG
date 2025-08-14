package august14th2025;

import org.testng.annotations.Test;

public class ContinuationOfTestNGAttributes {

    //testName --> Provide the name for the test case that we are automating
    //Same testCaseName will be displayed on the console for the test cases that we are executing
    //By Default testName is ""

    //suiteName --> This is a descriptive field, where we mention which suite does the test case belong
    //It can either belong to smoke,regression,sanity etc...
    //By Default suiteName is ""

    //invocationTimeOut --> Within this time limit only, all the invocations of the test case shall be completed
    //invocationTimeOut works only when we are using with invocationCount
    //Here we pass the time in milli seconds
    //By Default it will be zero --> No time limit

    //timeOut --> Within this time limit only, the current test case execution should be completed
    //By Default it will be zero --> No Time Limit

    //dependsOnMethods --> If a method is dependant on the execution of other test methods
    //Ex: For every test case to be executed, it is dependant on the login scenario. If the login scenario is not working, then there is no point in continuing the execution of the test cases
    //We can pass multiple method names
    //By Default it will be ""

    //alwaysRun = true --> Irrespective of whether my dependant test case fails, we still want to continue the executions
    //By default it will be false

    //ignoreMissingDependencies = true --> If the dependant method does not exist in the current suite, just ignore it and continue the execution
    //By Default it will be false

    //expectedExceptions --> We know that a particular test case is failing because of certain exception. we are indicating at the run time that
    //this is a known failure for me. Mark this test case as passed since it's a known failure

    @Test(description = "Fifth Test Case", testName = "TC-005", suiteName = "Regression", invocationCount = 10, invocationTimeOut = 3000)
    public void fifthTestCase() throws InterruptedException {
        //If the test cases are not completed within the given time, it throws ThreadTimeOutException
        System.out.println("Fifth Test Case");
        Thread.sleep(1000); //Pausing my execution for 3 seconds
    }

    @Test(description = "First Test Case", testName = "TC-001", suiteName = "Smoke", timeOut = 2000)
    public void firstTestCase() throws InterruptedException {
        //Since the test case is not completed within 2 secs, it will throw ThreadTimeOutException
        System.out.println("This is my first test case");
        Thread.sleep(5000);
    }

    @Test(description = "Second Test Case", testName = "TC-002", suiteName = "Regression", expectedExceptions = RuntimeException.class)
    public void secondTestCase() {
        System.out.println("This is my second test case");
        throw new RuntimeException("Failed Scenario");
    }

    //When we are using dependsOnMethods --> We need to pass the test method name
    //If the dependant test case is failing, then the current test case will be ignored
    @Test(description = "Third Test Case", testName = "TC-003", suiteName = "Sanity", dependsOnMethods = "secondTestCase", alwaysRun = true)
    public void thirdTestCase() {
        System.out.println("This is my third test case");
    }

    //If the method name passed in dependsOnMethods attribute does not exist in the current suite, then it blocks the execution of whole test suite
    @Test(description = "Fourth Test Case", testName = "TC-004", suiteName = "Smoke", dependsOnMethods = "luckyMethods", ignoreMissingDependencies = true)
    public void fourthTestCase() {
        System.out.println("This is my fourth test case");
    }
}
