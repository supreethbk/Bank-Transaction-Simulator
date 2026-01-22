import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    public LoginUI() {
        setTitle("Bank Login");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245, 250, 255));

        JLabel title = new JLabel("Secure Bank Login", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(0, 102, 204));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(main.getBackground());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField acc = new JTextField(15);
        JPasswordField pin = new JPasswordField(15);

        JButton login = new JButton("Login");
        JButton register = new JButton("Create Account");

        login.setBackground(new Color(0, 153, 76));
        login.setForeground(Color.WHITE);

        register.setBackground(new Color(0, 102, 204));
        register.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Account Number"), gbc);
        gbc.gridx = 1;
        form.add(acc, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("PIN"), gbc);
        gbc.gridx = 1;
        form.add(pin, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(login, gbc);
        gbc.gridx = 1;
        form.add(register, gbc);

        login.addActionListener(e -> {
            try {
                int accNo = Integer.parseInt(acc.getText());
                int p = Integer.parseInt(new String(pin.getPassword()));
                BankAccount user = UserStore.getUser(accNo);

                if (user != null && user.checkPin(p)) {
                    dispose();
                    new DashboardUI(user);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Login");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        register.addActionListener(e -> {
            dispose();
            new RegisterUI();
        });

        main.add(title, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);

        setContentPane(main);
        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginUI();
    }
}
