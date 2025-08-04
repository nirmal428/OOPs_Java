package Class;

import java.util.Scanner;

public class passing_class_to_function {
    public static class Student{          // Creating a new data type
        String name;
        int rollNo ;
        double percentage;
    }

    public static  void fun(Student x){
        System.out.println(x.name);
    }
    public static void main(String[] args) {

        // Object x and s Creation
        Student x=new Student(); // Declaration
        x.name ="Akhil";
        x.rollNo=94;
        x.percentage=92.5;
        fun(x);
    }
}
