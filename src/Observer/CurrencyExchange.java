package Observer;

// CurrencyExchange.java
import java.util.ArrayList;
import java.util.List;

public class CurrencyExchange implements ISubject {
    private List<IObserver> observers = new ArrayList<>();
    private double usdRate;
    private double eurRate;
    private double btcRate;

    public void setRates(double usdRate, double eurRate, double btcRate) {
        this.usdRate = usdRate;
        this.eurRate = eurRate;
        this.btcRate = btcRate;
        notifyObservers();
    }

    @Override
    public void registerObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (IObserver observer : observers) {
            observer.update(usdRate, eurRate, btcRate);
        }
    }
}