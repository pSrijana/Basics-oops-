package polymorphismexample;

public class PerformSum {
    //same method acting in multiple forms - method overloading & compile time polymorphism
    //same method is overloaded with diff parameters
    public void sum(int a,int b){
        int sum=a+b;
        System.out.println(sum);
    }
    public void sum(int a,int b,int c){
        int sum=a+b+c;
        System.out.println(sum);
    }
    public void sum(float a,float b){
        float sum=a+b;
        System.out.println(sum);
    }


}
