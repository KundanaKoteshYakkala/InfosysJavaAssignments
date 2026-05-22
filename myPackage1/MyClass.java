package myPackage1;
import myPackage.Kotesh;
//import myPackage.Display;
class Display extends Kotesh{
	public Display() {
		System.out.println(name);
	}
}

public class MyClass{
	public static void main(String[] args) {
		Display d = new Display();
		Kotesh k = new Kotesh();
		//System.out.println(k.name);
	}
}
