package Observer;

// NewsAgencyObserver.java
public class NewsAgencyObserver implements IObserver {
    private String agencyName;

    public NewsAgencyObserver(String agencyName) {
        this.agencyName = agencyName;
    }

    @Override
    public void update(double usdRate, double eurRate, double btcRate) {
        System.out.println(agencyName + " (Новостное агентство): Срочные новости рынка!");
        System.out.println("  Курс USD: " + usdRate + " руб. | Курс EUR: " + eurRate + " руб. | Курс BTC: " + btcRate + " руб.");
    }
}