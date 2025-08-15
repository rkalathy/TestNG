package august15th2025;

import org.testng.annotations.*;

public class TESTNGAnnotations {

    int counter=0;

    //Different Annotations in TESTNG:
    //1. BeforeSuite --> Define the set of actions that needs to be performed before running the whoe suite
        //Ex: Killing of existing browsers, clean up or back up of results folder, Generating a common results folder for the current executions

    //2. AfterSuite --> Define a set of actions that needs to be performed after the completion of the test suite execution
        //Ex: Generating the Reports, Printing the results in the Excel File, Cleanup of Framework Objects etc..

    //3. BeforeClass --> Define the set of actions before running the test cases for that particular class
        //Ex: Intializing those particular class objects, Setup of test data for that particular class etc, Initialization of web driver etc..

    //4. AfterClass --> Define the set of actions after running the test cases for that particular class
        //Ex: Tracking of the results for the cases executed in the class, Generation of excel reports as per the modules, Generation of extent reports etc...

    //5. BeforeMethod --> Which runs before each and every test case
        //Ex: Login to the application, launch of the application, pre-requisite activities before the API call

    //6. AfterMethod --> Which runs after each and every test case
        //Ex: Post Activities once the api call is completed, Logout from the application

    //7. Test --> This is where we write the current business logic

    //8. BeforeTest --> Used very rarely, performs the required activities before running a particular test module in XML File
    //9. AfterTest  --> Used very rarely, performs the required activities after running a particular test module in XML File

    //10. BeforeGroup
    //11. AfterGroup

    //Order of Execution:
    //BeforeSuite --> BeforeClass --> BeforeMethod --> Test --> AfterMethod --> AfterClass --> AfterSuite

    @BeforeSuite
    public void runBeforeSuite()
    {
        System.out.println("Running the test cases before the execution of the given suite");
    }

    @AfterSuite
    public void runAfterSuite()
    {
        System.out.println("Running the test cases after the execution of the given suite");
    }

    @BeforeTest
    public void runBeforeTest()
    {
        counter++;
        System.out.println("Running the test cases before the execution of the given test module in the xml file");
    }

    @AfterTest
    public void runAfterTest()
    {
        System.out.println(counter);
        System.out.println("Running the test cases after the execution of the given test module in the xml file");
    }

    @BeforeClass
    public void runBeforeClass()
    {
        System.out.println("Running the test cases before the execution of the test cases for the given class");
    }

    @AfterClass
    public void runAfterClass()
    {
        System.out.println("Running the test cases after the execution of the test cases for the given class");
    }

    @BeforeMethod
    public void runBeforeMethod()
    {
        System.out.println("Running the test cases before executing a given test cases");
    }

    @AfterMethod
    public void runAfterMethod()
    {
        System.out.println("Running the test cases after executing a given test cases");
    }

    @Test
    public void firstTestCase()
    {
        System.out.println("Executing the first test case");
    }

    @Test
    public void secondTestCase()
    {
        System.out.println("Executing the second test case");
    }

    @Test
    public void thirdTestCase()
    {
        System.out.println("Executing the third test case");
    }
}
