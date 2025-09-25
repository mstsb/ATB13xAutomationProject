package Parallel_By_Tests;

import org.testng.annotations.Test;

public class UISmoke {

    @Test

    public void test1()
    {
        System.out.println("test1 " + Thread.currentThread().getId());
    }

    @Test
    public void test4()
    {
        System.out.println("test4 " + Thread.currentThread().getId());
    }
}
