import java.util.HashMap;

public class UserStore {
    static HashMap<Integer, BankAccount> users = new HashMap<>();

    static void addUser(BankAccount acc) {
        users.put(acc.accountNo, acc);
    }

    static BankAccount getUser(int accNo) {
        return users.get(accNo);
    }
}
