package Strings;

public class demothree {
public static void main(String[] args) {
	
	// string is immutable in java
	
	// a
	String s ="irise";
	System.out.println(System.identityHashCode(s));
	// b
	s= s.toLowerCase();
	System.out.println(System.identityHashCode(s));
	// c
	s=s.toUpperCase();
	
	System.out.println(System.identityHashCode(s));

  System.out.println(s);
  

}
}
