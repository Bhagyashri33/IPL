package stringforloop;

import java.util.Scanner;

public class usernamecreator {
	public static void main(String[] args) {
		 
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the name : ");
		String name = sc.next();
		
		System.out.println("Enter your last name : ");
		String lastname = sc.next();
		
		System.out.println("Enter your birth year : ");
		int birthyear = sc.nextInt();
		
		for(int i =0; i<6 && i<name.length(); i++) {
			if(i==0) {
				System.out.print(name.charAt(2));	
			}
		}
		for(int j =0; j<5 && j<lastname.length(); j++) {
			if(j==0) {
				System.out.print(lastname.charAt(2));
			}
		}
		 String yearStr = String.valueOf(birthyear);
	        for(int k = 3; k < yearStr.length(); k++) {
	            if(k == 4) {  // Only take the first digit
	                System.out.print(yearStr.charAt(k));
	                break;
				
		}
			
		}
	}}




 