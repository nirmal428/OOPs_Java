package Class;

import java.util.Scanner;

public class input {
    public static class Student{          // Creating a new data type
        String name;
        int rollNo ;
        double percentage;
    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        // Object x and s Creation
        Student x=new Student(); // Declaration
        x.name ="Akhil";
        x.rollNo=94;
        x.percentage=92.5;

        Student s=new Student();
        s.name="Jaya";
        s.rollNo=54;
        s.percentage=89.9;
    }
}
