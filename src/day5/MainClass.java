package day5;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student obj = new Student("Arun",20);
		obj.display();
		
		Student obj1 = new Student();
		obj1.display();
		
		Student obj2 = new Student(70);
		obj2.display();
	}

}
