package contas.entities;

/**
 * Conta poupança. A classe é final: ninguém pode criar subclasses dela.
 */
public final class SavingsAccount extends Account {

    private Double interestRate;

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(Integer number, String holder, Double balance, Double interestRate) {
        super(number, holder, balance);
        this.interestRate = interestRate;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public void updateBalance() {
        balance += balance * interestRate;
    }

    /** Poupança não paga a taxa de saque. Método final: não pode ser sobrescrito. */
    @Override
    public final void withdraw(double amount) {
        balance -= amount;
    }
}
