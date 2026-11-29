package Code_With_Modassir;
class base{
    int num1;
    public void setNum1(int x){
        num1 = x;
    }
    public int getNum1(){
        return num1;
    }
}

class base2 extends base{
    int num2;
    public void setNum2(int y){
        num2 = y;
    }
    public int getNum2(){
        return num2;
    }
}

public class CWH_45_Inheritance {
    public static void main(String args []){
        // Printing x from the class base
        base x = new base();
        x.setNum1(334);
        System.out.println("The value of x is : " + x.getNum1());

        // Printing x from the class base2 using inheritance method (extends)
        base2 x2 = new base2();
        x2.setNum1(871);
        System.out.println("The value of x is : " + x2.getNum1());
    }
}
