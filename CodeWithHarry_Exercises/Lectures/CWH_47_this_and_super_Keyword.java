package Code_With_Modassir;
class ekClass{
    int a;
    public int getA(){
        return a;
    }
    ekClass(int n){
        this.a = n; // "this" is a way for us to reference an object
        System.out.println("I am a constructor n " + a);
    }
    public int numOne(){
        return 1;
    }
}

class doClass extends ekClass{
    doClass(int c, int n){
        super(n);
        System.out.println("I am a constructor c " + c);
    }
}

public class CWH_47_this_and_super_Keyword {
    public static void main(String[] args) {
        ekClass e = new ekClass(13);
        System.out.println("Yes, " + e.getA());
        doClass d = new doClass(43,78);
    }
}
