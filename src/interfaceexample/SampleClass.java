package interfaceexample;

public class SampleClass implements SampleInterface, SampleInterface2 { //whereas in class it's not possible
    @Override
    public void sample1() {
        System.out.println("sample1");
        System.out.println(SampleInterface.c);
    }

    @Override
    public void sample2() {
        System.out.println("sample2");
        System.out.println(SampleInterface.b);
    }

    @Override
    public void sample3() {
        System.out.println("sample3");
        System.out.println(SampleInterface.a);
    }

    @Override
    public void sample5() {
        System.out.println("sample5");
    }

    @Override
    public void sample7() {
        System.out.println("sample7");
    }
}
