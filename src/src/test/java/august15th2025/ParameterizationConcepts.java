package august15th2025;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterizationConcepts {

    @Parameters({"A","B"}) //In order to access these parameters from the XML File, we have to run the test cases from XML File
    @Test(description = "Reading the data from the XML file")
    public void testReadTheDataFromTheXMLFile(String a, String b)
    {
        System.out.println(a+"----"+b);
    }
}
