
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankBalanceGUI extends JFrame {
private double balance = 0.0;

private JTextField amountField;
private JLabel balanceLabel;
private JPanel panel;

public BankBalanceGUI() {
    setTitle("My Virtual Bank");
    setSize(400, 300);
    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    setLocationRelativeTo(null);


panel = new JPanel();
panel.setLayout(new GridLayout(0, 1, 5, 5));
add(panel);

balanceLabel = new JLabel("Current Balance: $0.00");
panel.add(balanceLabel);

amountField = new JTextField();
panel.add(amountField);

JButton setBalanceButton = new JButton("Set Balance");
panel.add(setBalanceButton);

setBalanceButton.addActionListener(e -> {
    try {
        double amount = Double.parseDouble(amountField.getText());

        if (amount >= 0) {
            balance = amount;
            balanceLabel.setText(
                String.format("Current Balance: $%.2f", balance)
            );
        } else {
            JOptionPane.showMessageDialog(this,
                "Please enter a positive balance.");
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
            "Please enter a valid number.");
    }
});

JButton depositButton = new JButton("Deposit");
panel.add(depositButton);

depositButton.addActionListener(e -> {
    try {
        double amount = Double.parseDouble(amountField.getText());

        if (amount > 0) {
            balance += amount;
            balanceLabel.setText(
                String.format("Current Balance: $%.2f", balance)
            );
            amountField.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                "Please enter a positive deposit amount.");
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
            "Please enter a valid number.");
    }
});
JButton withdrawButton = new JButton("Withdraw");
panel.add(withdrawButton);

withdrawButton.addActionListener(e -> {
    try {
        double amount = Double.parseDouble(amountField.getText());

        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                balanceLabel.setText(
                    String.format("Current Balance: $%.2f", balance)
                );
                amountField.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Insufficient funds.");
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "Please enter a positive withdrawal amount.");
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
            "Please enter a valid number.");
    }
});
JButton exitButton = new JButton("Exit");
panel.add(exitButton);

exitButton.addActionListener(e -> {
    JOptionPane.showMessageDialog(this,
        String.format("Final Account Balance: $%.2f", balance));
    System.exit(0);
});


}

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        BankBalanceGUI bank = new BankBalanceGUI();
        bank.setVisible(true);
    });
}

}
