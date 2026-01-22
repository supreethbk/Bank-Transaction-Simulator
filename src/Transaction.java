import java.util.Date;

public class Transaction {
    String type;
    double amount;
    Date date = new Date();

    Transaction(String t, double a) {
        type = t;
        amount = a;
    }

    public String toString() {
        return date + " | " + type + " | ₹" + amount;
    }
}
