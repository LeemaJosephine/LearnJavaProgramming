package day9;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Scanner;


public class ExceptionHandling {

	public void calculate() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value for a: ");
		int a = sc.nextInt();
		System.out.println("Enter the value for b: ");
		int b = sc.nextInt();
		int result =0;
		
		int[] arr = {1,2,3,4,5};
		int arrElement = 0;
		
		String name=null;
		int strlength=0;
		
		// Checked Exception
		try {
			FileReader fr = new FileReader("C://test//file.txt");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File not found check the path");
			e.printStackTrace();
		}
		
		// Unchecked Exception
		try {
			System.exit(0);  // this will terminate the program
			// Opening a file
			arrElement = arr[2];  // ArrayIndexOutOfBoundsException
			result = a/b;  // ArithemeticException
			strlength = name.length();
			
			
		} catch(ArithmeticException e) {
			
			System.out.println("Oops!!! You have entered 0 by mistake");
		} catch (ArrayIndexOutOfBoundsException e) {
			
			System.out.println("Oops!! You are trying to access element out of index");
			
		} catch(Exception e) {
			
			System.out.println("Used to catch other exception that occurs apart from the one specified");
			//e.printStackTrace();  // will print the exception
		} finally {
			System.out.println("Iam finally block, I will be executed.");
		}
		
		
		System.out.println("The result is: " +result);
		System.out.println("The array element is: "+arrElement);
		System.out.println("The length of the string is: " +strlength);
		System.out.println("End of Program");
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ExceptionHandling obj = new ExceptionHandling();
		obj.calculate();
		
	}

}
