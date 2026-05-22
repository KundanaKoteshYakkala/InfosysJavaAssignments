package ExceptionNotes;
class A{
	void display() {
		try {
			System.out.println(5/0);			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Thank you for using application.");
		}
	}
}

class B{
	void display() {
		try {
			System.out.println(5/0);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Thank you for using application.");
		}
	}
}
public class Block_finally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a = new A();
		B b = new B();
		a.display();
		b.display();
	}

}
