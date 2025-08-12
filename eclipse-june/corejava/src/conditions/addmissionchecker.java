package conditions;

public class addmissionchecker {

	public static void main(String[]args) {
		
		int maths= 5;
		int science= 55;
		int english= 55;
		int age= 19;
		
		
		 int totalmarks= maths+ science+ english;
		 // 1 age > 17
		 // 2 every subject marks is greater than 50
		 // 3 total marks is grater than 160
		 
		  if (age>17) {
			  if (maths>50 && science>50 && english>50) {
				  if (totalmarks>160) {
					  if (maths>50) {
				  System.out.println("he is eligible");
				  
				  }
				  else {
					  
					 System.out.println("he is not eligible due to total marks < =160");
				  }}
				  else {
					  System.out.println("not eligible beacause one subject has >50");
				  }}
			  
				  else {
					  
					  System.out.println("not eligible beacause age is <17");
				  }
				 {{
					  
					  System.out.println("not eligible because has less marks in maths");
				  }
			  }
			  
		  

	
		  }
	
	
	
	
	}
}
