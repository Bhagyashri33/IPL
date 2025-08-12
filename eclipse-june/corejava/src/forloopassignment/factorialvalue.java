package forloopassignment;

import java.util.Scanner;

public class factorialvalue {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value of number");
		
		int num = sc.nextInt();

	
long fact = 1;
for( int a = 1; a<=num; a++ ) {
	fact *=a;

	System.out.println("Factorial of " + num + " is: " + fact );
}

	}
}
