package ex_04_Testng_Basics;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Before_and_AFter_TC
{

    @BeforeTest()

    public void Before_Method()
    {
        System.out.println("Before");
    }

    @BeforeTest()

    public void ABefore_Method1()
    {
        System.out.println("Before1");
    }
    @Test

    public void test1()
    {
        System.out.println("This is test1");
    }

    @Test

    public void test2()
    {
        System.out.println("This is test2");
    }
    @AfterTest

    public void After_Method()
    {
        System.out.println("After");
    }
}
