package questionbank3;

public class agecategorychecker {

	public static void main(String[]args) {
		
		int age = 15;
		
		if (age>=0 && age <=12) {
			System.out.println("child");
		}
		else if (age>=13 && age <=17) {
			System.out.println("teen");
		}
		else if (age>=18 && age <=59)
			System.out.println("Adult");
		else if(age>=60) {
			System.out.println("senior");
		}
		else {
			System.out.println("invalide");
		}
	}
}
