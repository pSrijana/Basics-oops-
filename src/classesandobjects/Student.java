package classesandobjects;

public class Student {
    public int id;
    public String name;
    public String dob;
    public String grade;
    public String email;

    //default constructor
    public Student() {

    }

    //parameterized
    public Student(int id, String name, String dob, String grade, String email) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.grade = grade;
        this.email = email;
    }

    //converts object to string
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dob='" + dob + '\'' +
                ", grade='" + grade + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
