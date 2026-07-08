package day5;

public class Student {
	
	String name;
	int age;
	int marks;
	
	public Student() {  // No parameter -> Default constructor

		System.out.println("Default Constructor");
		name="John";
		age=20;
		
	}
	
	public Student(String name, int age) { // 2parameter
		
		System.out.println("Parameterized constructor");
		this.name = name;
		this.age = age;
	}
	
	public Student(int marks) { // 1 parameter
		
		this.marks=marks;
	}
	
//	public Student(int marks) {  // Same parameter with same data type will be consider as duplicate
//		
//		
//	}
	
	public void display() {
		
		System.out.println("The name of the student is: "+name);
		System.out.println("The age of the student is: "+age);
		System.out.println("The mark is: "+marks);
		
	}

}
