package Parallel_By_Tests;

import org.testng.annotations.Test;

public class DBSmoke {

    @Test

    public void test3()
    {
        System.out.println("test3 " + Thread.currentThread().getId());
    }
}
