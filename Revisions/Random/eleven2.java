package Revisions;
class Sphere{
    private int radius;
    private static final float PI = 3.14f;
    public int diameter(){
        return 2*radius;
    }
    public int getRadius(){
        return radius;
    }
    public void setRadius(int radius){
        if (radius<0){
            throw new IllegalArgumentException("Radius can not be negative.");
        }
        this.radius = radius;
    }
    public float surfaceArea(){
        return 4 * PI * radius * radius;
    }
    public float volume(){
        return (4f/3f)*(PI*radius*radius*radius);
    }
    public float circumference(){
        return 2 * PI * radius;
    }
}
public class eleven2 {
    public static void main(String[] args) {
        Sphere s1 = new Sphere();
        s1.setRadius(6);
        System.out.println("Radius : " + s1.getRadius() + " cm");
        System.out.println("Diameter : " + s1.diameter() + " cm");
        float TSA = s1.surfaceArea();
        System.out.printf("Total Surface Area = %.2f cm²%n", TSA);
        float v = s1.volume();
        System.out.printf("Volume of the Sphere = %.2f cm²%n" ,v);
        float c = s1.circumference();
        System.out.printf("Circumference of the Great Circle = %.2f cm%n", c);
    }
}