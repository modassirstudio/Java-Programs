package Code_With_Modassir;
class A{
    int a;
    public int mod(){
        return 4;
    }
    public void meth1(){
        System.out.println("I am method 1 of class A");
    }
}

class B extends A{
    @Override
    public void meth1(){
        System.out.println("I am method 1 of class B");
    }
    public void meth2(){
        System.out.println("I am method 2 of class B");
    }
}
public class CWH_48_Method_Overriding {
    public static void main(String[] args) {
        A a = new A();
        a.meth1();

        B b = new B();
        b.meth1();
    }
}
