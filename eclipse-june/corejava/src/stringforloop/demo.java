package stringforloop;

public class demo {
	public static void main(String[] args) {
		 String day = "monday";
		 System.out.println(day);
		 int length = day.length();
		 System.out.println(length);
		 
		 for(int i = 0; i<day.length();i++) {
			 char c = day.charAt(i);
			 System.out.println(day.charAt( i));
			 
		 }
	}

}
