package whileloopassignment;

import java.util.Scanner;

public class oddnumber {
public static void main(String[] args) {
	
	Scanner sc= new Scanner(System.in);
	System.out.println("enter the number : ");
	int n = sc.nextInt();
	
	int a= 1;
	while(a<=10) {
		if(a%2==1)
			System.out.println(a+n);
		a++;
			
	}
	
}
}
