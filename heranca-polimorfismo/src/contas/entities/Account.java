package contas.entities;

/**
 * Superclasse (classe base) das contas.
 * O atributo balance é "protected" para que as subclasses possam alterá-lo.
 */
public class Account {

    private Integer number;
    private String holder;
    protected Double balance;

    public Account() {
    }

    public Account(Integer number, String holder, Double balance) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    /** Saque com taxa de 5.0 */
    public void withdraw(double amount) {
        balance -= amount + 5.0;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public String toString() {
        return String.format("#%d %s - saldo: $ %.2f (%s)",
                number, holder, balance, getClass().getSimpleName());
    }
}
