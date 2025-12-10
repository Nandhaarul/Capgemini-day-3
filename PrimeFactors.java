import java.util.Scanner;

public class PrimeFactors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int N = sc.nextInt();

        // Validation
        if (N <= 1) {
            System.out.println("Please enter a number greater than 1.");
            return;
        }

        System.out.println("Prime factors of " + N + " are:");

        // Brute force prime factorization
        for (int i = 2; i * i <= N; i++) {
            while (N % i == 0) {
                System.out.print(i + " ");
                N = N / i;
            }
        }

        // If remaining N is a prime number > 1
        if (N > 1) {
            System.out.print(N);
        }

        sc.close();
    }
}
