package session2;

public class TestLogics {

	public static void main(String[] args) {
		//testPrime();
		//primeNumberBetween100to200();
		
		//testPallindrome();
		//pallindromeNumbersBetween100to200();
		
		//testAmstrong();
		//amstrongNumbersBetween100to500();
		
		sumOfDigits();

	}

	private static void sumOfDigits() {
		int num = 3498;//24
		int temp = num;
		int rem = 0;
		int rev = 0;
		while(num>0) {
			rem = num % 10;
			//rev = rev * 10 + rem;
			//rev = rev+ rem*rem*rem;
			rev = rev + rem;
			num = num/10;
		}
		
		System.out.println("Sum of digits = "+rev);
	}

	private static void amstrongNumbersBetween100to500() {
		for(int a=100; a<=500;a++) {
			int num = a;
			int temp = num;
			int rem = 0;
			int rev = 0;
			while(num>0) {
				rem = num % 10;
				rev = rev+ rem*rem*rem;
				num = num/10;
			}
			if(temp==rev) {
				System.out.println(a+" is Amstrong");
			}
		}
		
	}

	private static void testAmstrong() {
		int num = 407;
		int temp = num;
		int rem = 0;
		int rev = 0;
		while(num>0) {
			rem = num % 10;
			//rev = rev * 10 + rem;
			rev = rev+ rem*rem*rem;
			num = num/10;
		}
		if(temp==rev) {
			System.out.println("Amstrong");
		}else {
			System.out.println("Not Amstrong");
		}
		
	}

	private static void pallindromeNumbersBetween100to200() {
		for(int a = 100; a<=2000;a++) {
			
			int num = a;
			int temp = num;
			int rem = 0;
			int rev = 0;
			while(num>0) {
				rem = num % 10;
				rev = rev * 10 + rem;
				num = num/10;
			}
			if(temp==rev) {
				System.out.println(a+" is Pallindrome");
			}
			
		}
		
	}

	private static void testPallindrome() {
		int num = 132;
		int temp = num;
		int rem = 0;
		int rev = 0;
		while(num>0) {
			rem = num % 10;
			rev = rev * 10 + rem;
			num = num/10;
		}
		if(temp==rev) {
			System.out.println("Pallindrome");
		}else {
			System.out.println("Not pallindrome");
		}
	}

	private static void primeNumberBetween100to200() {

		int count = 0;
		int sum = 0;
		for(int a=100; a<=200; a++) {
			int num = a;			
			boolean flag = false;
			for (int i = 2; i <= num/2; i++) {
				if (num % i == 0) {
					flag = true;
					break;
				}
			}

			if (flag == false) {
				count++;
				sum = sum+a;
				System.out.println(a+ " is a prime Number");
			} 
			
		}
		System.out.println("Total prime number between 100 to 200 are = "+count);
		System.out.println("Total sum of prime numbers between 100 to 200 are = "+sum);
		
	}

	private static void testPrime() {
		int num = 101;
		boolean flag = false;
		for (int i = 2; i <= num/2; i++) {
			if (num % i == 0) {
				flag = true;
				break;
			}
		}

		if (flag == false) {
			System.out.println("Number is prime");
		} else {
			System.out.println("Number is not prime");
		}

	}

}
