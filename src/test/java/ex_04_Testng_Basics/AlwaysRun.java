package ex_04_Testng_Basics;

import org.testng.annotations.Test;

public class AlwaysRun {

@Test

public void test1()
{
    System.out.println("test1");
   int i = 2/0;
}

@Test(dependsOnMethods = "test1", alwaysRun = true)

public void test2()
{
    System.out.println("Hello");
}

}
