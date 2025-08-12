package whileloopassignment;

import java.util.Scanner;

public class cube {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter the number :");
		 int cube = sc.nextInt();
		 int c = 1;
		while( c<=10) {
			
			System.out.println(c*c*c);
			c++;
		}
	}

}
