package impostos.entities;

/** Pessoa física */
public class Individual extends TaxPayer {

    private Double healthExpenditures;

    public Individual() {
        super();
    }

    public Individual(String name, Double anualIncome, Double healthExpenditures) {
        super(name, anualIncome);
        this.healthExpenditures = healthExpenditures;
    }

    public Double getHealthExpenditures() {
        return healthExpenditures;
    }

    public void setHealthExpenditures(Double healthExpenditures) {
        this.healthExpenditures = healthExpenditures;
    }

    /** Renda < 20000: 15%; senão 25%. Abate 50% dos gastos com saúde. */
    @Override
    public double tax() {
        double rate = getAnualIncome() < 20000.0 ? 0.15 : 0.25;
        double result = getAnualIncome() * rate - healthExpenditures * 0.5;
        return Math.max(result, 0.0);
    }
}
