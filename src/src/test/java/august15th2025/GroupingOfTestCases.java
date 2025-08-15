package august15th2025;

import org.testng.annotations.Test;

public class GroupingOfTestCases {

    @Test(testName = "TC-001",groups = "Smoke")
    public void testTC001(){
        System.out.println("TC-001");
    }

    @Test(testName = "TC-002",groups = "Regression")
    public void testTC002(){
        System.out.println("TC-002");
    }

    @Test(testName = "TC-003",groups = "Sanity")
    public void testTC003(){
        System.out.println("TC-003");
    }

    @Test(testName = "TC-004",groups = "Regression")
    public void testTC004(){
        System.out.println("TC-004");
    }
}
