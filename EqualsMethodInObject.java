class Student{
    String name;
    Student(String name){
        this.name = name;
    }
    public boolean equals(Object obj) {
    	Student other = (Student)obj;
    	if(this.name.equals(other.name)) return true;
    	return false;
    }
}

class Employees{
	String name;
	Employees(String name){
		this.name = name;
	}
}

public class EqualsMethodInObject {

	public static void main(String[] args) {
		Employees e1 = new Employees("Kushvanth");
		Employees e2 = new Employees("Kushvanth");
		System.out.println(e1.equals(e2));
		
		Object obj1 = new Student("Kotesh");
        Object obj2 = new Student("Kotesh");
        System.out.println(obj1.equals(obj2));
	}

}
