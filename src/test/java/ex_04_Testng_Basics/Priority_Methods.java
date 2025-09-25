package ex_04_Testng_Basics;

import org.testng.annotations.Test;
public class Priority_Methods {

@Test(priority = -3)
public void t()
{
    System.out.println("-3");
}

    @Test(priority = -1)
    public void a()
    {
        System.out.println("-1");
    }

    @Test(priority = 0)
    public void c()
    {
        System.out.println("0");
    }

    @Test
    public void b()
    {
        System.out.println("NO");
    }

    @Test(priority = 1)
    public void d()
    {
        System.out.println("1");
    }

    @Test(priority = 2)
    public void e()
    {
        System.out.println("2");
    }
}
