package classesandobjects;

public class Demo {
    public int a = 100;
    public static int b = 50;

    public void demo1()
    {
//        a=2;
//        b=4;
        System.out.println("Non-static");   //object is required
    }
    public static void demo2()
    {
//        a=10; we cannot use here
//        b=11; only static varaible are used
        System.out.println("Static"); //object is not required
    }
}
