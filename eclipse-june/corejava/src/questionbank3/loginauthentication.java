package questionbank3;

import java.util.Scanner;

public class loginauthentication {
	public static void main(String[] args) {
		
	

	Scanner sc = new Scanner (System.in);
	
	 String username= "Bhagyashri";
	 String password = "sonunebhagyashri1@gmail.com";
	 
	 System.out.println("Enter username :" );
	 String username1= sc.next();
	 
System.out.println("Enter password");
String password1=sc.next();

if(username.equals(username1) && password1.equals(password)) {
	System.out.println("Access granted");
} 
else {
	System.out.println("Access Denied");
}

}
}