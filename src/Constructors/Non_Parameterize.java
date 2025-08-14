package Constructors;

public class Non_Parameterize {
    public static void main(String[] args) {
        Student1 s1=new Student1();

    }
}
class Student1{
    String name;
    int roll;

    Student1(){
        System.out.println("constructors is called ....");
    }
}