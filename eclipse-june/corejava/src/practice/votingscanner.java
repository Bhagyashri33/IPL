package practice;

import java.util.Scanner;

public class votingscanner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter the age");
		int  age = sc.nextInt();
	

		if (age >= 18) {
			System.out.println(" eligibal for voting");
		}
 
		else {
			System.out.println("not eligibal for voting");
		}

	}
}
