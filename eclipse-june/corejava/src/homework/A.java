package homework;

public class A {
	
	 A ( long l){
		System.out.println(l);
		
	}
	A (int a) {
		System.out.println(a);
	}
	  A (int d, int c){
		System.out.println(d + c);
		
	}
	  
	  public  static void  main(String[] args) {
		  
		  
		 A a = new A(100,200);
		 A a1 = new A(100);
		 A a2 = new A(10000l);
		 
	  }
	
}
