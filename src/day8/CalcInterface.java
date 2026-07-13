package day8;

public interface CalcInterface {

	public void mod();
	
	void tan();
	
	// After Java 8 it started to support implemented methods only if its marked as default. 
	default void display() {
		System.out.println("Display method from Interface");
	}
}

