package Scanner;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		 System.out.println("enter value of a : ");
		 int a = sc.nextInt();
		 System.out.println("value of a" + a);
		 
		 
		 System.out.println("enter value of b :");
		 int b = sc.nextInt();
		 System.out.println("value of b" + b);
		 
		 
		 Calculator c = new Calculator();
		 c.printSum(a,b);
		 c.printSub(a,b);
		 c.printMulti(a,b);
		 c.printDiv(a,b);
		 
		 
		 
		 }
	
	public void printSum(int a , int b) {
		
		int sum = a+b;
		System.out.println("Addition is :" + sum);
	}
	
	
public void printSub(int a , int b) {
		
		int sub = a-b;
		System.out.println("substraction is :" + sub);
}

public void printMulti(int a , int b) {
	
	int multi = a*b;
	System.out.println("multiplication  is :" + multi);

}
public void printDiv(int a , int b) {
	
	int div = a/b;
	System.out.println("division is :" + div);
}
}
