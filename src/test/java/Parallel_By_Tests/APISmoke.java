package Parallel_By_Tests;

import org.testng.annotations.Test;

public class APISmoke {

    @Test

    public void test2()
    {
        System.out.println("test2 " + Thread.currentThread().getId());
    }
}
