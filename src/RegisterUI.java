import javax.swing.*;
import java.awt.*;

public class RegisterUI extends JFrame {

    public RegisterUI() {
        setTitle("Create Account");
        setSize(450, 400);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(230, 240, 255));

        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(0, 70, 140));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(main.getBackground());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField name = new JTextField(15);
        JTextField acc = new JTextField(15);
        JPasswordField pin = new JPasswordField(15);
        JTextField bal = new JTextField(15);

        JButton register = new JButton("Register");
        register.setBackground(new Color(0, 153, 255));
        register.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Name"), gbc);
        gbc.gridx = 1;
        form.add(name, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Account No"), gbc);
        gbc.gridx = 1;
        form.add(acc, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("PIN"), gbc);
        gbc.gridx = 1;
        form.add(pin, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        form.add(new JLabel("Initial Balance"), gbc);
        gbc.gridx = 1;
        form.add(bal, gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        form.add(register, gbc);

        register.addActionListener(e -> {
            try {
                BankAccount account = new BankAccount(
                        name.getText(),
                        Integer.parseInt(acc.getText()),
                        Integer.parseInt(new String(pin.getPassword())),
                        Double.parseDouble(bal.getText())
                );
                UserStore.addUser(account);
                JOptionPane.showMessageDialog(this, "Account Created!");
                dispose();
                new LoginUI();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        main.add(title, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);

        setContentPane(main);
        setVisible(true);
    }
}
