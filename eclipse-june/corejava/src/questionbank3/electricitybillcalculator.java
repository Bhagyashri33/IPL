package questionbank3;

public class electricitybillcalculator {
	public static void main(String[]args) {
		
		int unit = 100;
		
		if(unit<=100) {
			System.out.println("5 $/ unit");
		}
		 else if (unit<=101 && unit>=300) {
			System.out.println("7 $/ unit");
		}
		 else if (unit== 300) {
			 System.out.println("10 $ /unit");
		 }
		 else {
			 System.out.println("invalid input ");
		 }
	}

}
