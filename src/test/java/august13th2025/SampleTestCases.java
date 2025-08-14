package august13th2025;


import org.testng.annotations.Test;

public class SampleTestCases {

    //In the same JAVA File, we can have multiple test cases
    //Test Cases will be executed in alphabetical order --> Which is wrong
    //Test Cases will be executed in ASCII order of method names --> Correct
    //A-Z = 65-90, a-z=97-122

    //Now we want to define the order of the execution, we will use the concept of priority
    //priority ranges from -n to n and by default priority of a test case is zero

    //description --> Providing information about the test case that we are working on, so that anyone working in the project will understand

    //invocationCount --> Determines how many times we want to run the test case
    //By Default it will be 1 for every test case

    //enabled=false --> That particular test case will not executed
    //By Default it will be enabled=true

    //skipFailedInvocations = true --> Skip the executions of the remaining runs for the test case
    //if the test case fails
    //skipFailedInvocations works only with invocationCount
    //By Default it will be false

    @Test(priority = 4,description = "Sasmple Test Case Four",enabled = false)
    public void TheTestCase()
    {
        System.out.println("De Frost The Test Case");
    }

    @Test(priority = 4,description = "Sample Test Case Three",invocationCount = 10,skipFailedInvocations = true)
    public void UniversalTestCase()
    {
        System.out.println("Universal The Test Case");
        throw new RuntimeException("Test Case Failing");
    }

    @Test(priority = 2,description = "Sample Test Case Two") //Represents one test case
    public void sampleTestCase()
    {
        System.out.println("This is my first test case");
    }

    @Test(priority = -1,description = "Sample Test Case One")
    public void sampleTestCaseTwo()
    {
        System.out.println("This is my second test case");
    }

    @Test(priority = 5,description = "Sample Test Case None")
    public void sampleTestCaseThree()
    {
        System.out.println("This is my third test case");
    }
}
