import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    public DashboardUI(BankAccount acc) {
        setTitle("Welcome, " + acc.name);
        setSize(420, 380);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Bank Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel buttons = new JPanel(new GridLayout(5, 1, 10, 10));
        buttons.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));
        buttons.setBackground(main.getBackground());

        JButton dep = new JButton("Deposit");
        JButton wit = new JButton("Withdraw");
        JButton bal = new JButton("Check Balance");
        JButton hist = new JButton("Transaction History");
        JButton logout = new JButton("Logout");

        JButton[] btns = {dep, wit, bal, hist, logout};
        for (JButton b : btns) {
            b.setBackground(new Color(0, 102, 204));
            b.setForeground(Color.WHITE);
            buttons.add(b);
        }

        dep.addActionListener(e ->
                acc.deposit(Double.parseDouble(JOptionPane.showInputDialog("Amount"))));

        wit.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        acc.withdraw(Double.parseDouble(JOptionPane.showInputDialog("Amount")))
                                ? "Success" : "Insufficient Balance"));

        bal.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Balance: ₹" + acc.balance));

        hist.addActionListener(e ->
                JOptionPane.showMessageDialog(this, acc.history()));

        logout.addActionListener(e -> {
            dispose();
            new LoginUI();
        });

        main.add(title, BorderLayout.NORTH);
        main.add(buttons, BorderLayout.CENTER);

        setContentPane(main);
        setVisible(true);
    }
}
