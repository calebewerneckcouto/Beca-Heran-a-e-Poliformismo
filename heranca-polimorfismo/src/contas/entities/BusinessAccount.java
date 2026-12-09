package contas.entities;

/**
 * Subclasse: BusinessAccount "é-uma" Account, com limite e operação de empréstimo.
 */
public class BusinessAccount extends Account {

    private Double loanLimit;

    public BusinessAccount() {
        super();
    }

    public BusinessAccount(Integer number, String holder, Double balance, Double loanLimit) {
        super(number, holder, balance); // reaproveita o construtor da superclasse
        this.loanLimit = loanLimit;
    }

    public Double getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    /** Empréstimo com taxa de 10.0 (só compila porque balance é protected) */
    public void loan(double amount) {
        if (amount <= loanLimit) {
            balance += amount - 10.0;
        }
    }

    /** Saque normal da superclasse e mais 2.0 de desconto */
    @Override
    public void withdraw(double amount) {
        super.withdraw(amount);
        balance -= 2.0;
    }
}
