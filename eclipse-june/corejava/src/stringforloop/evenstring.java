package stringforloop;

public class evenstring {
	public static void main(String[] args) {
		
		String day = "monday am";
		int length = day.length();
		System.out.println(day);
		System.out.println(length);
		for(int i = 0; i<day.length(); i++) {
			if(i%2==0) {
				System.out.println(day.charAt(i));
			}
		}
	}

}
