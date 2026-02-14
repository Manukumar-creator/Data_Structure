package Data_Structure;

public class Factorial {
	static int factorialss(int n) {
		if(n==1) return 1;
		 return n*factorialss(n-1);
		
		
	}
	public static void main(String [] args) {
		System.out.println(factorialss(5));
	}
}



//	public static void main(String [] rags) {
//	int num =5;
//	int fact=1;
//	
//	for(int i=1; i<=num; i++) {
//		fact=fact*i;
//	
//	}
//	System.out.println(fact);
//	}
//	
	
	
	
	
	
	
	
	
	
	
	

