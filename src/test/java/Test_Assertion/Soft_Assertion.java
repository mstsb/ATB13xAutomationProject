package Test_Assertion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assertion {

@Test

public void test()
{
    SoftAssert s = new SoftAssert();
    s.assertEquals("Tanuja","tanuja");
    System.out.println("print");
    s.assertAll(); 
}
}
