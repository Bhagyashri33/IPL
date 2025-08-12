package questionbank3;

import java.util.Scanner;

public class taxbracketchecker {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Income");
		
	double income = sc.nextInt();
	
	
	if(income<2.5) {
		System.out.println("No tax");
	}
	else if( income<=2.5 && income>=5) {
		System.out.println("5% tax");
		
	}
	else if(income<=5 && income>=10) {
		System.out.println("20% tax");
	}
	else if(income<=10) {
		System.out.println("30% tax ");
	}
	else {
		System.out.println("invalid ammunt");
	}
	}
}
