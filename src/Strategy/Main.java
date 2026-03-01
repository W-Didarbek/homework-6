package Strategy;

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentContext context = new PaymentContext();

        while (true) {
            System.out.println("\nВыберите способ оплаты:");
            System.out.println("1. Банковская карта");
            System.out.println("2. PayPal");
            System.out.println("3. Криптовалюта");
            System.out.println("4. Выход");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4) {
                System.out.println("Программа завершена");
                break;
            }

            System.out.print("Введите сумму оплаты: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите номер карты: ");
                    String cardNumber = scanner.nextLine();
                    System.out.print("Введите имя владельца: ");
                    String name = scanner.nextLine();
                    context.setPaymentStrategy(new CreditCardPayment(cardNumber, name));
                    break;
                case 2:
                    System.out.print("Введите email: ");
                    String email = scanner.nextLine();
                    context.setPaymentStrategy(new PayPalPayment(email));
                    break;
                case 3:
                    System.out.print("Введите адрес кошелька: ");
                    String wallet = scanner.nextLine();
                    context.setPaymentStrategy(new CryptoPayment(wallet));
                    break;
                default:
                    System.out.println("Неверный выбор");
                    continue;
            }

            context.executePayment(amount);
        }

        scanner.close();
    }
}