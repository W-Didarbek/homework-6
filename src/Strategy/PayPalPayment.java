package Strategy;

// PayPalPayment.java
public class PayPalPayment implements IPaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата через PayPal на сумму " + amount + " руб. Email: " + email);
    }
}
