package Revisions;

class random {
    int x;

    // Default constructor (implicitly provided by Java if no other constructor is defined)
    public random() {
        x = 10;  // Initialize x to 10
    }
}

public class eleven3 {
    public static void main(String[] args) {
        random obj = new random();  // Calls the default constructor
        System.out.println("x = " + obj.x);    // Output: 10
    }
}
