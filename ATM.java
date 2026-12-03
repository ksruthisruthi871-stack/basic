import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter your 4-digit PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                System.out.println("Access Granted");
                return;
            } else {
                attempts--;

                if (attempts > 0) {
                    System.out.println("Incorrect PIN");
                    System.out.println("Remaining attempts: " + attempts);
                } else {
                    System.out.println("Account Temporarily Locked");
                }
            }
        }
    }
}