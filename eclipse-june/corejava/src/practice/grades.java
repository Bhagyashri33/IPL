package practice;


 import java.util.Scanner;
 
 
public class grades {
	
		static Scanner sc = new Scanner(System.in);
		
		public static void main(String[]args) {
			
			System.out.println("enter the marks");
			int marks = sc.nextInt();
			
			
			if (marks>=90) {
				System.out.println("Grade A");
				
			}
			
			else  if(marks>= 80){
				System.out.println("Grade B ");
				
			}
			
			else if (marks>=70) {
				System.out.println("Grade C");
				
			}
			
			else if (marks>=60) {
				System.out.println("Grade D");
				
			}
			else if (marks >=35) {
				
				System.out.println("fail");
			}
			
			
			
		}
	
	

}
