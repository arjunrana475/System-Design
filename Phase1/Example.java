package Phase1;

class Student {
    String name;
    static String college = "AKTU";

    Student(String name) {
        this.name = name;
    }
}

public class Example {
    public static void main(String[] args) {
        Student s1 = new Student("Arjun");
        Student s2 = new Student("Rahul");

        s1.name = "Aman";
        s1.college = "IIT Delhi";

        System.out.println(s1.name);
        System.out.println(s1.college);
        System.out.println(s2.name);
        System.out.println(s2.college);
        
    }
}
