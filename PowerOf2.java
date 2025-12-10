public class PowerOf2 {
    public static void main(String[] args) {

        // Check if argument is provided
        if (args.length == 0) {
            System.out.println("Please provide N as a command-line argument.");
            return;
        }

        int N = Integer.parseInt(args[0]);

        // Validate input
        if (N < 0 || N >= 31) {
            System.out.println("N must be between 0 and 30.");
            return;
        }

        int power = 1;

        System.out.println("Powers of 2:");

        for (int i = 0; i <= N; i++) {
            System.out.println("2^" + i + " = " + power);
            power = power * 2;
        }
    }
}
