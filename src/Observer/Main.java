package Observer;

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyExchange exchange = new CurrencyExchange();

        BankObserver bank = new BankObserver("Сбербанк");
        InvestorObserver investor = new InvestorObserver("Иванов");
        NewsAgencyObserver news = new NewsAgencyObserver("РИА Новости");

        exchange.registerObserver(bank);
        exchange.registerObserver(investor);
        exchange.registerObserver(news);

        while (true) {
            System.out.println("\n--- Биржевой монитор ---");
            System.out.println("1. Установить новые курсы валют");
            System.out.println("2. Добавить наблюдателя");
            System.out.println("3. Удалить наблюдателя");
            System.out.println("4. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите курс USD: ");
                    double usd = scanner.nextDouble();
                    System.out.print("Введите курс EUR: ");
                    double eur = scanner.nextDouble();
                    System.out.print("Введите курс BTC: ");
                    double btc = scanner.nextDouble();
                    scanner.nextLine();

                    exchange.setRates(usd, eur, btc);
                    break;

                case 2:
                    System.out.println("Типы наблюдателей:");
                    System.out.println("1. Банк");
                    System.out.println("2. Инвестор");
                    System.out.println("3. Новостное агентство");
                    System.out.print("Выберите тип: ");
                    int type = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Введите имя: ");
                    String name = scanner.nextLine();

                    switch (type) {
                        case 1:
                            exchange.registerObserver(new BankObserver(name));
                            break;
                        case 2:
                            exchange.registerObserver(new InvestorObserver(name));
                            break;
                        case 3:
                            exchange.registerObserver(new NewsAgencyObserver(name));
                            break;
                    }
                    System.out.println("Наблюдатель добавлен");
                    break;

                case 3:
                    System.out.println("Функция удаления наблюдателей (упрощенно)");
                    exchange.removeObserver(bank);
                    System.out.println("Банк удален");
                    break;

                case 4:
                    System.out.println("Программа завершена");
                    scanner.close();
                    return;
            }
        }
    }
}