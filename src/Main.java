import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Account account = new Account("123456789", 1968, 1000.0, 650.0);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your PIN: ");
        int inputPin = scanner.nextInt();

        System.out.print("Enter withdrawal amount: ");
        double amount = scanner.nextDouble();

        if (!account.validatePin(inputPin)) {
            System.out.println("withdrawal fail");
        } else {
            boolean success = account.withdraw(amount, inputPin);
            if (success) {
                System.out.println("Withdrawal successful. New balance: " + account.getBalance());
            } else {
                System.out.println("Withdrawal failed (insufficient funds or limit exceeded).");
            }
        }

        scanner.close();
    }
}
