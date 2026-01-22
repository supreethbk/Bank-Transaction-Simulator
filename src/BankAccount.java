import java.util.ArrayList;

public class BankAccount {
    String name;
    int accountNo;
    int pin;
    double balance;
    ArrayList<Transaction> history = new ArrayList<>();

    public BankAccount(String name, int acc, int pin, double bal) {
        this.name = name;
        this.accountNo = acc;
        this.pin = pin;
        this.balance = bal;
    }

    boolean checkPin(int p) {
        return pin == p;
    }

    void deposit(double amt) {
        balance += amt;
        history.add(new Transaction("Deposit", amt));
    }

    boolean withdraw(double amt) {
        if (amt <= balance) {
            balance -= amt;
            history.add(new Transaction("Withdraw", amt));
            return true;
        }
        return false;
    }

    String history() {
        if (history.isEmpty()) return "No transactions";
        StringBuilder sb = new StringBuilder();
        for (Transaction t : history)
            sb.append(t).append("\n");
        return sb.toString();
    }
}
