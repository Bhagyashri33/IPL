
package stringforloop;

public class vowels {
	public static void main(String[] args) {
		 String day = "monday";
		 System.out.println(day);
		 int length = day.length();
		 System.out.println(length);
		 
		 for(int i = 0; i<day.length();i++) {
			 if(day.charAt(i) !='a' && day.charAt(i) !='e' && day.charAt(i) !='i'&& day.charAt(i) !='o'&& day.charAt(i) !='u') {
			 System.out.println(day.charAt( i));
			 
		 }
	}

}
}