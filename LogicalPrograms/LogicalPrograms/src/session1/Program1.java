package session1;

public class Program1 {

	public static void main(String[] args) {

		int[] arr = { 1,2,3,4,1,3,1,2,4,1,1,3,4};

		int highest = arr[0];

		for (int i = 1; i < arr.length; i++) {
			if (highest < arr[i]) {
				highest = arr[i];
			}
		}

		System.out.println("highest value of array = " + highest);

	}
}
