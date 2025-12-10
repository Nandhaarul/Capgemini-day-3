import java.util.Scanner;

public class HarmonicNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Harmonic Value N: ");
        int N = sc.nextInt();

        // Validation
        if (N <= 0) {
            System.out.println("N must be greater than 0.");
            return;
        }

        double harmonic = 0.0;

        // Compute harmonic series
        for (int i = 1; i <= N; i++) {
            harmonic = harmonic + (1.0 / i);
        }

        // Output
        System.out.println("The " + N + "th Harmonic Value is: " + harmonic);

        sc.close();
    }
}
