package week1day2;

public class Fibonacciseries {

	public static void main(String[] args) {
		 // Number of terms to print
        int n = 8;
        // Initialize the first two numbers of the series
        int firstNum = 0;
        int secondNum = 1;

        System.out.println("Fibonacci series up to " + n + " terms:");

        for (int i = 1; i <= n; ++i) {
            System.out.print(firstNum + ", ");

            // Compute the next term
            int nextNum = firstNum + secondNum;
            // Update variables for the next iteration
            firstNum = secondNum;
            secondNum = nextNum;
        }

	}

}
