package ex_04_Testng_Basics;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class Before_and_AfterMethods {

    @BeforeMethod
    public void t()
    {
        System.out.println("-3");
    }

    @Test
    public void a()
    {
        System.out.println("-1");
    }

    @Test
    public void c()
    {
        System.out.println("0");
    }

    @Test
    public void b()
    {
        System.out.println("NO");
    }

    @Test
    public void d()
    {
        System.out.println("1");
    }

    @AfterMethod
    public void e()
    {
        System.out.println("2");
    }
}
