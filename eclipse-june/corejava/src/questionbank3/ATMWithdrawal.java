package questionbank3;

public class ATMWithdrawal {

	public static void main (String [] args) {
		
		int balance = 5000;
		int withdrawl = 100;
	
		if(withdrawl<=100 && withdrawl<=balance) {
			System.out.println("approve");
			
		}
		else {
			System.out.println("Reject");
		}
	}
}
