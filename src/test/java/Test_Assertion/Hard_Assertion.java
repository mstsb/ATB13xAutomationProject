package Test_Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assertion {

@Test
public void test1()
{
    Assert.assertEquals("Tanuja","tanuja");
    System.out.println("no print");
}
}
