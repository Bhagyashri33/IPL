package questionbank3;

public class characterclassifier {
	 
	 public static void main (String[]args) {
		 
		 char c = 'C';
		if  (c>='A' && c<='Z'){
			System.out.println("Upper case");
			
		}
		else {
			System.out.println("it is not upper case");
		}
		if(c>='a' && c<='z') {
		System.out.println("lower case");
	 }
	 else {
		 System.out.println("it is not lower case");
	 }
 if (c>='0' && c<='9') {
	 System.out.println("it is digit");
 }
 else {
	 System.out.println("it is not digit");
 }
}
}
 