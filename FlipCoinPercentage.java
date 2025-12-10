import java.util.Random;
import java.util.Scanner;

public class FlipCoinPercentage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Input
        System.out.print("Enter number of times to flip the coin: ");
        int n = sc.nextInt();

        // Validate input
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        int heads = 0;
        int tails = 0;

        // Logic
        for (int i = 0; i < n; i++) {
            double value = random.nextDouble(); 

            if (value < 0.5) {
                tails++;
            } else {
                heads++;
            }
        }

        // Percentage calculation
        double headPercent = (heads * 100.0) / n;
        double tailPercent = (tails * 100.0) / n;

        // Output
        System.out.println("Heads Percentage: " + headPercent + "%");
        System.out.println("Tails Percentage: " + tailPercent + "%");

        sc.close();
    }
}
