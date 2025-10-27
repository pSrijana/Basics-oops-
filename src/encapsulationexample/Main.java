package encapsulationexample;

public class Main {
    public static void main(String[] args) {
        Teacher t1 = new Teacher();
        //t1.id=123; cannot due to pvt access

        t1.setId(123);
        t1.setName("Jack");
        t1.setEmail("jack@gmail.com");
        t1.setQualification("bba");
        t1.setSalary(120000.0);
        System.out.println(t1);
        System.out.println(t1.getQualification());
        System.out.println(t1.getSalary());

    }

}
