package contas.application;

import contas.entities.Account;
import contas.entities.BusinessAccount;
import contas.entities.SavingsAccount;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Demonstrações: herança, upcasting/downcasting, sobreposição, super e polimorfismo.
 */
public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        System.out.println("=== HERANÇA ===");
        BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.0);
        bacc.deposit(100.0);  // método herdado de Account
        bacc.loan(200.0);     // método próprio da subclasse
        System.out.println(bacc);

        System.out.println("\n=== UPCASTING ===");
        Account acc1 = bacc; // subclasse -> superclasse (automático)
        Account acc2 = new BusinessAccount(1003, "Bob", 0.0, 200.0);
        Account acc3 = new SavingsAccount(1004, "Anna", 0.0, 0.01);
        System.out.println(acc1 + "\n" + acc2 + "\n" + acc3);

        System.out.println("\n=== DOWNCASTING ===");
        BusinessAccount acc4 = (BusinessAccount) acc2; // superclasse -> subclasse (cast explícito)
        acc4.loan(100.0);
        System.out.println(acc4);

        // BusinessAccount acc5 = (BusinessAccount) acc3; // compila, mas dá ClassCastException
        if (acc3 instanceof BusinessAccount) {
            BusinessAccount acc5 = (BusinessAccount) acc3;
            acc5.loan(200.0);
            System.out.println("Loan!");
        }
        if (acc3 instanceof SavingsAccount) {
            SavingsAccount acc5 = (SavingsAccount) acc3;
            acc5.updateBalance();
            System.out.println("Update!");
        }

        System.out.println("\n=== SOBREPOSIÇÃO (@Override) E super ===");
        Account a = new Account(1001, "Alex", 1000.0);
        a.withdraw(200.0);          // 1000 - 200 - 5 = 795
        System.out.println(a);

        Account s = new SavingsAccount(1005, "Ana", 1000.0, 0.01);
        s.withdraw(200.0);          // 1000 - 200 = 800
        System.out.println(s);

        Account b = new BusinessAccount(1006, "Carlos", 1000.0, 500.0);
        b.withdraw(200.0);          // 1000 - 200 - 5 - 2 = 793
        System.out.println(b);

        System.out.println("\n=== POLIMORFISMO ===");
        Account x = new Account(1020, "Alex", 1000.0);
        Account y = new SavingsAccount(1023, "Maria", 1000.0, 0.01);
        x.withdraw(50.0); // usa Account.withdraw        -> 945.00
        y.withdraw(50.0); // usa SavingsAccount.withdraw -> 950.00
        System.out.printf("x: %.2f%ny: %.2f%n", x.getBalance(), y.getBalance());

        System.out.println("\n=== LISTA GENÉRICA: totalizar e depositar 10.00 em todas ===");
        List<Account> list = new ArrayList<>();
        list.add(new SavingsAccount(1001, "Alex", 500.0, 0.01));
        list.add(new BusinessAccount(1002, "Maria", 1000.0, 400.0));
        list.add(new SavingsAccount(1004, "Bob", 300.0, 0.01));
        list.add(new BusinessAccount(1005, "Anna", 500.0, 500.0));

        double sum = 0.0;
        for (Account acc : list) {
            sum += acc.getBalance();
        }
        System.out.printf("Total balance: %.2f%n", sum);

        for (Account acc : list) {
            acc.deposit(10.0);
        }
        for (Account acc : list) {
            System.out.printf("Updated balance for account %d: %.2f%n", acc.getNumber(), acc.getBalance());
        }
    }
}
