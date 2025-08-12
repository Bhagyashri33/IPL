package forloopassignment;

public class sumofoddnumbers {
public static void main(String[] args) {
	 int sum = 0;
	 for(int a = 1; a<=100; a++) {
		 if(a%2==1) {

				sum  = sum +a;
		 }
		 
	 }
	 System.out.println(sum);

}
}