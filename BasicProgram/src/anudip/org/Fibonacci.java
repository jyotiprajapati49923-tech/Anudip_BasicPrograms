package anudip.org;

public class Fibonacci {
	static int fibonacci(int n) {
		if(n <= 1) return n;
		int a=0, b=1 ,c=0;
		for (int i =2; i<=n; i++) {
			c=a+b;
			a=b;
			b=c;
			
		}
		return c;
		//return fibonacci(n-1) + fibonacci(n-2);
	}

	public static void main(String[] args) {
		System.out.println("fibonacci is: " + fibonacci(5));

	}

}
