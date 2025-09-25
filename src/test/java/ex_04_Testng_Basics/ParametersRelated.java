package ex_04_Testng_Basics;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersRelated {

@Parameters("Browser")
@Test

public void show1(String value)
{
    System.out.println("Hello");
    if(value.equalsIgnoreCase("Chrome"))
    {
        System.out.println("Chrome");
    }
    if(value.equalsIgnoreCase("firefox"))
    {
        System.out.println("firefox");
    }
}
}
