package Revisions;

class aboutMe{
    int salary;
    public int getSalary(){
        return salary;
    }

    String name;
    public String getName(){
        return name;
    }

    public void setName(String n){
        name = n;
    }
}

class cellPhone {
    String callFriend = "Calling Aman";
    String ring = "Ringing...";
    String vibrate = "Vibrating...";
    public void printDetails(){
        System.out.println(callFriend+"\n"+vibrate+"\n"+ring+"\n");
    }
}

class square{
    int side = 14;
    int area = side*side;
    int perimeter = 4*side;

    public void squareCalc(){
        System.out.println("Side of the Square is : " + side + " cm");
        System.out.println("The area of the Square is : " + area + " cm²");
        System.out.println("The perimeter of the Square is : " + perimeter + " cm\n");
    }
}

class rectangle{
    int length;
    int width;
    public int area(){
        return length*width;
    }
    public int perimeter(){
        return (2*(length+width));
    }
}

class circle{
    int radius = 6;
    int diameter = 2*radius;
    float pi = 3.14f;
    float area = pi*radius*radius;
    float circumference = 2*pi*radius;

    public void circleCalc(){
        System.out.println("Radius = " + radius + " cm, Pi = " + pi);
        System.out.println("Diameter of the Circle : " + diameter + " cm");
        System.out.println("Circumference of the Circle : " + circumference + " cm");
        System.out.println("Area of the Circle : " + area + " cm²");
    }
}
public class ten {
    public static void main(String[] args) {
        aboutMe me = new aboutMe();
        me.setName("Ayan");
        System.out.println("My name is : " + me.getName());
        me.salary = 140678;
        System.out.println("My salary in the MicroSoft company is : " + me.getSalary());

        cellPhone asus = new cellPhone();
        asus.printDetails();

        square box1 = new square();
        box1.squareCalc();

        rectangle box2 = new rectangle();
        box2.length = 28;
        box2.width = 13;
        System.out.println("Length = " + box2.length + " cm, " + "Width = " + box2.width + " cm");
        System.out.println("The area of the Rectangle is : " + box2.area() + " cm²");
        System.out.println("The perimeter of the Rectangle is : " + box2.perimeter() + " cm\n");

        circle round1 = new circle();
        round1.circleCalc();
    }
}
