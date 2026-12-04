package codeWithHarry;
class j {
	public void name() {
		System.out.println("I am class j's name method");
	}
	
	public void surname() {
		System.out.println("I am class j's surname method");
	}
}

class b extends j{
	public void name() {
		System.out.println("I am class b's name method");
	}
	
	public void surname() {
		System.out.println("I am class b's surname2 method");
	}
}
public class CWH_49_Dynamic_Method_Dispatch {
	public static void main(String [] args) {
		b obj = new b();
		obj.surname();
	}
}
