package Strings;

public class demotwo {
 public static void main(String[] args) {
 // using literls
	 // SCP -> if value is same it wont repeat
	 
	 String s = "bhagya";
	 String p = "bhagya";
	 String g = "jiiii";
	 
	 System.out.println(s.equals(p));
	 System.out.println(s== g);
	 System.out.println(s==p);
			 
			 
	 //using new keyword
	 //in heap memory
	 
	 String m= new String("java");
	 String c = new String("jeeeeeee");
	 String n = new String("java");
	 
	 System.out.println(m.equals(n));
	 System.out.println(c.equals(n));
	 System.out.println(m==n);
	 System.out.println(n==c);
	 
}
}
