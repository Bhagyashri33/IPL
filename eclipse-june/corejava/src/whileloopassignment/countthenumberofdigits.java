package whileloopassignment;

public class countthenumberofdigits {
 public static void main(String[] args) {
	
	 int a =1236;
	 int num= String.valueOf(Math.abs(a)).length();
	 
	 while(a<=0) {
		 System.out.println(num);
		 a++;
		 
	 }

 }
}
