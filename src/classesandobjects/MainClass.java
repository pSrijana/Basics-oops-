package classesandobjects;

public class MainClass {
    public static void main(String[] args) {
        Student st1 = new Student(); // create obj
        //System.out.println(st1);

        //assign values to objects
        st1.id = 566;
        st1.name = "Srijana";
        st1.dob = "13-02-2004";
        st1.grade = "Math";
        st1.email = "srij@flash.co";

        //System.out.println(st1);

        st1.grade = "10th";

        //System.out.println(st1);

        //parameterized
        //create objects and assign values
        Student st2 = new Student(578,"Madhu","240304","1st","madu@gmail.com");
        //System.out.println(st2);


        //static and non static
        Demo d1 = new Demo();
        System.out.println(d1.a);
        d1.demo1();
        System.out.println(Demo.b);
        Demo.demo2();

        //final keyword
        int x = 560;
        final int y = 89;
        System.out.println(x);
        System.out.println(y);
        x=600;
        //y=600; u cant change
        System.out.println(x);
        System.out.println(y);
    }
}
