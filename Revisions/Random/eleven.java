package Revisions;
class cylinder{
    public int radius;
    public int height;
    float pie = 3.14f;
    public int getRadius(){
        return radius;
    }
    public void setRadius(int radius){
        this.radius = radius;
    }
    public int getHeight(){
        return height;
    }
    public void setHeight(int height){
        this.height = height;
    }
    public float totalSurfaceArea(){
        return 2 * pie * radius * (height + radius);
    }
    public float volume(){
        return pie * radius * radius * height;
    }
}
class cylinder2 {
    private int radius;
    private int height;
    private static final float PI = 3.14f;

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
        this.radius = radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height < 0) {
            throw new IllegalArgumentException("Height cannot be negative");
        }
        this.height = height;
    }

    public float getTotalSurfaceArea() {
        return 2 * PI * radius * (height + radius);
    }

    public float getVolume() {
        return PI * radius * radius * height;
    }
}
public class eleven{
    public static void main(String[] args) {
        System.out.println("My Answer\n");
        cylinder c = new cylinder();
        c.setHeight(8);
        System.out.println("Height : " + c.getHeight() + " cm");
        c.setRadius(3);
        System.out.println("Radius : " + c.getRadius() + " cm");
        float surfaceArea = c.totalSurfaceArea();
        System.out.println("Total Surface Area of a Cylinder is : " + surfaceArea + " cm²");
        float v = c.volume();
        System.out.println("Volume of a Cylinder is : " + v + " cm²\n\n");

        System.out.println("Improved my Answer by DeepSeek\n");
        cylinder2 cylinder = new cylinder2();
        cylinder.setHeight(8);
        System.out.println("Height: " + cylinder.getHeight() + " cm");
        cylinder.setRadius(3);
        System.out.println("Radius: " + cylinder.getRadius() + " cm");
        float surfaceArea2 = cylinder.getTotalSurfaceArea();
        System.out.printf("Total Surface Area of a Cylinder is: %.2f cm²%n", surfaceArea2);
        float volume = cylinder.getVolume();
        System.out.printf("Volume of a Cylinder is: %.2f cm³%n", volume);
    }
}
