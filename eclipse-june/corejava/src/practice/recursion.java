package practice;

public class recursion {
	public static void countdown(int n) {
		 
		 if (n == 0) {
			 System.out.println("hiee");
		 
		  return ;
		 
		 
		 }
		   System.out.println(n);
		  // System.out.println("hello wolrd");
		   countdown(n-1);
		   
	}
	public static void main (String[] args) {
		countdown(100);
	}

}



