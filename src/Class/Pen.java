package Class;

public class Pen {
    public static void main(String[] args) {
        PenClass p1=new PenClass();
        p1.setColor("Red");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        p1.setColor("Blue");
        System.out.println(p1.color);
    }
}

class PenClass{
    String color;
    int tip;

    String getColor(){
        return  this.color;
    }
    void setColor(String newColor){
        color=newColor;
    }
    void setTip(int newTip){
        tip=newTip;
    }
}