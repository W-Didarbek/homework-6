package Observer;

// InvestorObserver.java
public class InvestorObserver implements IObserver {
    private String investorName;

    public InvestorObserver(String investorName) {
        this.investorName = investorName;
    }

    @Override
    public void update(double usdRate, double eurRate, double btcRate) {
        System.out.println(investorName + " (Инвестор): Новые курсы валют получены");
        if (usdRate > 75) {
            System.out.println("  Рекомендация: Продавать USD");
        }
    }
}