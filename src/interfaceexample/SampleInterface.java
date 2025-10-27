package interfaceexample;

public interface SampleInterface {
    public int a = 100;   //public static final int a = 100
    public final int b = 200;
    public static int c = 300;
    int d = 400;
    //in interface all variable are same whereas in class it acts different.
    //all variables in interface are public static final automatically by default


    public abstract void sample1();
    public void sample2();
    void sample3();
    public void sample7();

    //even if we donot mention abstract it automatically acts as abstract class
    //we cannot create the implementation

}
