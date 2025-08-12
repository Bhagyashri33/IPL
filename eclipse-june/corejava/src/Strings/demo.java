package Strings;

public class demo {
public static void main(String[]args) {
	 
	 String s = "Irise Institute";
	 System.out.println(s.length());
	 System.out.println(s.toLowerCase());
     System.out.println(s.toUpperCase());
     char c = s.charAt(0);
     System.out.println(c);
     
     System.out.println(s.concat("hiee"));
     System.out.println(s.endsWith(s));
     System.out.println(s.startsWith(s));
     int i = s.indexOf("c");
      System.out.println(i);
      System.out.println(s.contains(s));
      System.out.println(s.isEmpty());
System.out.println(s.isBlank());
}
}
