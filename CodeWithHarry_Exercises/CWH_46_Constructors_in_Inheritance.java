package Code_With_Modassir;
class base1{
    base1(){
        System.out.println("I am a constructor");
    }
    base1(int x){
        System.out.println("I am an overloaded constructor with value of x as : " + x);
    }
}
class derived1 extends base1{

    derived1(){
        // super(3);
        System.out.println("I am a derived constructor");
    }
    derived1(int x, int y){
        super(x);
        System.out.println("I am an overloaded constructor of derived with value of y : " + y);
    }
}

class childOfDerived extends derived1{
    childOfDerived(){
        System.out.println("I am a child of derived constructor");
    }
    childOfDerived(int x, int y, int z){
        super(x,y);
        System.out.println("I am an overloaded constructor of childOfDerived with value of z : " + z);
    }
}
public class CWH_46_Constructors_in_Inheritance {
    public static void main(String args[]){
        // base1 b = new base1();
        // derived1 d = new derived1();
        // derived1 d = new derived1(14, 23);
        childOfDerived cod = new childOfDerived();
        // childOfDerived cod = new childOfDerived(54, 76, 98);
    }
}
