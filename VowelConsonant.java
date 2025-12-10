import java.util.Scanner;

public class VowelConsonant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        // Check if alphabet
        if (!Character.isLetter(ch)) {
            System.out.println("Please enter a valid alphabet.");
        } else {
            char c = Character.toLowerCase(ch);

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                System.out.println(ch + " is a Vowel.");
            } else {
                System.out.println(ch + " is a Consonant.");
            }
        }

        sc.close();
    }
}
