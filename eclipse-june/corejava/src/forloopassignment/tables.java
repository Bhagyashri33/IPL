package forloopassignment;

import java.util.Scanner;

public class tables {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	
	System.out.println("enter the number");
	int table = sc.nextInt();
	for(int a = 1; a<=10; a++) {
		int num = a*2;
		System.out.println(num);
	}
}

}
