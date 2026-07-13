package day8;

public abstract class Calculator {

	int a;
	
	int b;
	
	int c; 
	
	public abstract void add();
	
	public abstract void sub();
	
	public abstract int mul();
	
	public abstract void div();
	
	public void print() {
		
		System.out.println("Method from abstract class");
	}
}
