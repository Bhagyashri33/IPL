package whileloop;

public class demo2 {
public static void main(String[] args) {
	
 
	int a =1;
	while(a<=10 ) {
		if (a==5) {
			a++;
			continue;
		}
		System.out.println(a);
		a++;
	}
}
}
