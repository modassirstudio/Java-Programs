package codeWithHarry;
class Circle22{
	public int radius;
	final float PI = 3.14f;
	Circle22(int r){
		this.radius = r;
	}
	
	public void areaOfCircle() {
		if(radius > 0) {
			float areaOfCircle =  (float) (PI * radius * radius);
			System.out.println("Area of Circle = " + areaOfCircle + " cm²");
		}else {
			System.out.println("Radius should be positive");
		}
	}
}

class cylinder22 extends Circle22{
	int height;
	cylinder22(int h){
		super(10);
		this.height = h;
	}
	
	public void volumeOfCylinder() {
		if(radius > 0 || height > 0) {
			float volumeOfCylinder = (float) (PI * radius * radius * height);
			System.out.println("Volume of Cylinder = " + volumeOfCylinder + " cm³");
		}else {
			System.out.println("Each values should be positive");
		}
	}
}

//class Rectangle{
//	
//}

//class Cuboid extends Rectangle{
//	
//}

public class CWH_52_Practice_Set_10 {
	public static void main(String [] args) {
		Circle22 c22 = new Circle22(12);
		c22.areaOfCircle();
		
		cylinder22 c222 = new cylinder22(8);
		c222.volumeOfCylinder();
	}
}
