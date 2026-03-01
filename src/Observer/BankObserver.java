package Observer;

// BankObserver.java
public class BankObserver implements IObserver {
    private String bankName;

    public BankObserver(String bankName) {
        this.bankName = bankName;
    }

    @Override
    public void update(double usdRate, double eurRate, double btcRate) {
        System.out.println(bankName + " (Банк): Обновление курсов - USD: " + usdRate + ", EUR: " + eurRate + ", BTC: " + btcRate);
    }
}