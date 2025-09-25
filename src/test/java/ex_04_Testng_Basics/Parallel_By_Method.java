package ex_04_Testng_Basics;

import org.testng.annotations.Test;

public class Parallel_By_Method {

@Test

public void test1()
{
    System.out.println("valid login " + Thread.currentThread().getId());
}

    @Test
    public void test2()
    {
        System.out.println("invalid login " + Thread.currentThread().getId());
    }
}
