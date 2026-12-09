package impostos.entities;

/** Pessoa jurídica */
public class Company extends TaxPayer {

    private Integer numberOfEmployees;

    public Company() {
        super();
    }

    public Company(String name, Double anualIncome, Integer numberOfEmployees) {
        super(name, anualIncome);
        this.numberOfEmployees = numberOfEmployees;
    }

    public Integer getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(Integer numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

    /** 16% de imposto; 14% se tiver mais de 10 funcionários. */
    @Override
    public double tax() {
        double rate = numberOfEmployees > 10 ? 0.14 : 0.16;
        return getAnualIncome() * rate;
    }
}
