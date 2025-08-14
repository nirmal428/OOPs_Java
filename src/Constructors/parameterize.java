package Constructors;

public class parameterize{
    public static void main(String[] args) {
        Student s1=new Student("Nirmal");
        System.out.println(s1.name);
    }
}

class Student{
    String name;
    int roll;

    Student(String name){
        this.name=name;
    }
}
