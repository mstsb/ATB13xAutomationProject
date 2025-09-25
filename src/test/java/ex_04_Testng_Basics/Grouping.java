package ex_04_Testng_Basics;

import org.testng.annotations.Test;

public class Grouping
{
    @Test(groups = {"smoke", "reg"})

    public void reg_Smoke()
    {
        System.out.println("Reg and Smoke");
    }

    @Test(groups = {"reg", "sanity"})

    public void reg_Sanity()
    {
        System.out.println("Reg and Sanity");
    }

    @Test(groups = "reg")

    public void reg()
    {
        System.out.println("Reg");
    }
}
