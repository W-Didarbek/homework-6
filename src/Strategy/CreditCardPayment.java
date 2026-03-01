package Strategy;

// CreditCardPayment.java
public class CreditCardPayment implements IPaymentStrategy {
    private String cardNumber;
    private String name;

    public CreditCardPayment(String cardNumber, String name) {
        this.cardNumber = cardNumber;
        this.name = name;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата банковской картой на сумму " + amount + " руб. Карта: " + cardNumber + ", Владелец: " + name);
    }
}
