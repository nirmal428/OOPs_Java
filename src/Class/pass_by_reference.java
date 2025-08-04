package Class;



public class pass_by_reference {

    public static void main(String[] args) {
        Student x=new Student();
        x.name="Abhinav";
        x.rln=98;
        x.percentage=98.9;
        System.out.println(x.name);
        change(x);
        System.out.print(x.name);
    }
    public static void change(Student x){
        x.name="Priyanshu";
    }
    // CLASSES ARE PASS BY REFERENCE

    public static class Student{
        String name;
        int rln;
        double percentage;
    }

}
