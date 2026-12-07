package codeWithHarry;

class Cylinder {
	private static final double PI = 3.14159265359;
	private String type;
	private int radius;
	private int height;
	
	public Cylinder(String type, int radius, int height) {
		this.type = type;
		setRadius(radius);
		setHeight(height);
		System.out.println("Type: " + type + "\nRadius: " + radius + " cm\nHeight: " + height + " cm");
	}
	
	public Cylinder(String type) {
		this.type = type;
		System.out.println("Type : " + type);
	}
	
	public void setRadius(int radius) {
		if(radius > 0) {
			this.radius = radius;
		}else {
			System.out.println("Error: Radius must be positive");
		}
	}
	
	public void setHeight(int height) {
		if(height > 0) {
			this.height = height;
		}else {
			System.out.println("Error: Height must be positive");
		}
	}
	
	public int getRadius() {
		return radius;
	}
	
	public int getHeight() {
		return height;
	}
	
	public String getType() {
		return type;
	}
	
	public float calculateSurfaceArea() {
		if(radius <= 0 || height <= 0) {
			System.out.println("Error: Radius and height must be set before calculation");
			return 0;
		}
		return (float) ((2 * PI * radius * height) + (2 * PI * radius * radius));
	}
	
	public float calculateVolume() {
		if(radius <= 0 || height <= 0) {
			System.out.println("Error: Radius and height must be set before calculation");
			return 0;
		}
		return (float)(PI * radius * radius * height);
	}
	
	public void displayCalculations() {
		System.out.println("\n--- " + type + " Calculations ---");
        System.out.println("Radius: " + radius + " cm");
        System.out.println("Height: " + height + " cm");
        System.out.println("Total Surface Area: " + calculateSurfaceArea() + " cm²");
        System.out.println("Volume: " + calculateVolume() + " cm³");
	}
}

public class CWH_Practice_Set_09{
	public static void main(String[] args) {
System.out.println("=== Cylinder Program ===\n");
        
        // Demonstration 1: Using constructor with all parameters
        System.out.println("1. Cylinder with full constructor:");
        Cylinder cylinder1 = new Cylinder("Solid Cylinder", 12, 9);
        cylinder1.displayCalculations();
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Demonstration 2: Using constructor with only type, then setters
        System.out.println("2. Cylinder with partial constructor and setters:");
        Cylinder cylinder2 = new Cylinder("Hollow Cylinder");
        cylinder2.setRadius(8);
        cylinder2.setHeight(15);
        
        // Using getters to display values
        System.out.println("Radius (via getter): " + cylinder2.getRadius() + " cm");
        System.out.println("Height (via getter): " + cylinder2.getHeight() + " cm");
        cylinder2.displayCalculations();
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Demonstration 3: Error handling
        System.out.println("3. Error handling demonstration:");
        Cylinder cylinder3 = new Cylinder("Test Cylinder");
        cylinder3.setRadius(5); // Invalid radius
        cylinder3.setHeight(10);
        cylinder3.displayCalculations(); // Will show error messages
	}
}

/*
class cylinder {
	String type;
	public cylinder(String t) {
		this.type = t;
		System.out.println("Type : " + t);
	}
	private int radius;
	private int height;
	private final double pie = 3.14159265359;
	
	public void setRadius(int r) {
		this.radius = r;
	}
	
	public void setHeight(int h) {
		this.height = h;
	}
	
	public int getRadius() {
		return radius;
	}
	
	public int getHeight() {
		return height;
	}
	
	public float surfaceArea() {
		return (float) ((2 * pie * radius * height) + (2 * pie * radius * radius));
	}
	
	public float volume() {
		return (float)(pie * radius * radius * height);
	}
	
	public void displayCalc() {
		System.out.println("Total Surface Area = " + surfaceArea() + " cm²");
		System.out.println("Volume = " + volume() + " cm²");
	}
}

class cylinderWithConstructor{
	private int radius2;
	private int height2;
	private final double pie2 = 3.14159265359;
	String type2;
	
	cylinderWithConstructor(String t2, int r2, int h2){
		this.radius2 = r2;
		this.height2 = h2;
		this.type2 = t2;
		
		System.out.println("Type : " + t2 + "\nRadius = " + r2 + " cm\nHeight = " + h2 + " cm");
	}
	
	public float surfaceArea2() {
		return (float) ((2 * pie2 * radius2 * height2) + (2 * pie2 * radius2 * radius2));
	}
	
	public float volume2() {
		return (float)(pie2 * radius2 * radius2 * height2);
	}
	
	public void displayCalc() {
		System.out.println("Total Surface Area = " + surfaceArea2() + " cm²");
		System.out.println("Volume = " + volume2() + " cm²");
	}
}

public class CWH_Practice_Set_09 {
	public static void main(String [] args) {
		cylinder c = new cylinder("Cylinder");
		c.setRadius(12);
		int r = c.getRadius();
		System.out.println("Radius = " + r + " cm");
		
		c.setHeight(9);
		int h = c.getHeight();
		System.out.println("Height = " + h + " cm");
		c.displayCalc();
		
		System.out.println();
		
		cylinderWithConstructor c2 = new cylinderWithConstructor("Cylinder", 12, 9);
		c2.displayCalc();
	}
}
*/
