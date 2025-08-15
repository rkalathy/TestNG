package august14th2025;

import org.testng.annotations.Test;

public class DependsOnMethodsAndPriorityConcepts {

    //If we are using dependsOnMethods and priority in the same test case
    //then dependsOnMethods will override the concept of priority and it will start executing the dependant test case first

    @Test(description = "First Test Case", priority = 1)
    public void firstTestCase() {
        System.out.println("First Test Case");
    }

    @Test(description = "Second Test Case", priority = 2, dependsOnMethods = "thirdTestCase")
    public void secondTestCase() {
        System.out.println("Second Test Case");
    }

    @Test(description = "Third Test Case", priority = 3)
    public void thirdTestCase() {
        System.out.println("Third Test Case");
    }

    @Test(description = "Fourth Test Case", priority = 4)
    public void fourthTestCase() {
        System.out.println("Fourth Test Case");
    }
}
