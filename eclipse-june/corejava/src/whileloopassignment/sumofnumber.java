package whileloopassignment;

import java.util.Scanner;

public class sumofnumber {
	public static void main(String[] args) {
		Scanner sc=  new Scanner(System.in);
		System.out.println("Enter the digit");
		int num = sc.nextInt();
		int a = 0;
		int b = Math.abs(num);
		
	while(b>0) {
		int d= b%10;
		a+=d;
		b/=10;
	}
		System.out.println(a);
		a++;
	
		
	}

}
