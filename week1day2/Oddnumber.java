package week1day2;

public class Oddnumber {

	public static void main(String[] args) {
		 System.out.println("Odd numbers from 1 to 10 are:");

		for (int i = 1; i <=10; i++) {
			//condition for checking the Odd number
			if (i%2!=0) {
				System.out.println("Odd numbers:"+i);
			}			
		}

		System.out.println("Even numbers from 1 to 10 are:");

		for (int i = 1; i <=10; i++) {
			//condition for checking the Even number
			if (i%2==0) {
				System.out.println("Even numbers:"+i);
			}			
		}
	}
		
}
