package ui;

import java.awt.*;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;

import javax.swing.*;

import model.Category;
import model.Wallet;
import store.WalletStore;

public class WalletWindow {

    private final WalletStore store = new WalletStore();
    private Wallet wallet = new Wallet();

    private final JTextField depositField = new JTextField();
    private final JTextField costField = new JTextField();
    private final JComboBox<Category> categoryBox = new JComboBox<>(Category.values());

    private final JLabel depositLabel = Theme.title("0");
    private final JLabel costLabel = Theme.title("0");
    private final JLabel cashLabel = Theme.title("0");
    private final Map<Category, CategoryBar> bars = new EnumMap<>(Category.class);
    private final JLabel messageLabel = Theme.message();

    private final JFrame frame;

    public WalletWindow() {
        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.add(header(), BorderLayout.NORTH);
        content.add(main(), BorderLayout.CENTER);
        content.add(messageLabel, BorderLayout.SOUTH);

        frame = Theme.window("Wallet", content, 780, 760);

        try {
            wallet = store.load();
        } catch (IOException e) {
            Theme.error(messageLabel, "Could not read data/wallet.txt. Adding something will replace it.");
        }

        showWallet();
        frame.setVisible(true);
        depositField.requestFocusInWindow();
    }

    private JPanel header() {
        JPanel texts = new JPanel(new GridLayout(2, 1, 0, 2));
        texts.setOpaque(false);
        texts.add(Theme.title("Wallet"));
        texts.add(Theme.hint("Add your money and your costs, and see what is left"));

        JPanel right = new JPanel(new GridBagLayout());
        right.setOpaque(false);
        right.add(Theme.dangerButton("Clear all", e -> clear()));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(texts, BorderLayout.CENTER);
        header.add(right, BorderLayout.EAST);

        return header;
    }

    private JPanel main() {
        JPanel totals = new JPanel(new GridLayout(1, 3, 14, 0));
        totals.setOpaque(false);
        totals.add(Theme.card(null, Theme.hint("Total deposit"), depositLabel));
        totals.add(Theme.card(null, Theme.hint("Total cost"), costLabel));
        totals.add(Theme.card(null, Theme.hint("In cash"), cashLabel));

        // Pressing Enter in a field does the same as its button.
        depositField.addActionListener(e -> addDeposit());
        costField.addActionListener(e -> addCost());

        JPanel forms = new JPanel(new BorderLayout(0, 14));
        forms.setOpaque(false);
        forms.add(Theme.card("Add a deposit",
                Theme.field("Amount", depositField),
                Theme.primaryButton("Deposit", e -> addDeposit())), BorderLayout.NORTH);
        forms.add(Theme.card("Add a cost",
                Theme.field("Category", categoryBox),
                Theme.field("Amount", costField),
                Theme.primaryButton("Add cost", e -> addCost())), BorderLayout.CENTER);

        for (Category category : Category.values())
            bars.put(category, new CategoryBar(category.toString()));

        JPanel lower = new JPanel(new BorderLayout(14, 0));
        lower.setOpaque(false);
        lower.add(forms, BorderLayout.WEST);
        lower.add(Theme.card("Where the money went", bars.values().toArray(new JComponent[0])), BorderLayout.CENTER);

        JPanel main = new JPanel(new BorderLayout(0, 14));
        main.setOpaque(false);
        main.add(totals, BorderLayout.NORTH);
        main.add(lower, BorderLayout.CENTER);

        return main;
    }

    private void addDeposit() {
        try {
            long amount = readAmount(depositField);

            wallet.addDeposit(amount);
            save(String.format("%,d added to your wallet.", amount));
            depositField.setText("");
        } catch (IllegalArgumentException e) {
            Theme.error(messageLabel, e.getMessage());
        }
    }

    private void addCost() {
        try {
            long amount = readAmount(costField);
            Category category = (Category) categoryBox.getSelectedItem();

            wallet.addCost(category, amount);
            save(String.format("%,d added to %s.", amount, category));
            costField.setText("");
        } catch (IllegalArgumentException e) {
            Theme.error(messageLabel, e.getMessage());
        }
    }

    private void clear() {
        int answer = JOptionPane.showConfirmDialog(frame, "Set every amount back to 0? You can't undo this.",
                "Clear all", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (answer == JOptionPane.YES_OPTION) {
            wallet = new Wallet();
            save("Everything is back to 0.");
        }
    }

    private long readAmount(JTextField field) {
        String text = field.getText().strip();

        if (!text.matches("[0-9]{1,9}") || Long.parseLong(text) == 0)
            throw new IllegalArgumentException("Amount should be a whole number from 1 to 999999999.");

        return Long.parseLong(text);
    }

    private void save(String message) {
        showWallet();

        try {
            store.save(wallet);
            Theme.success(messageLabel, message);
        } catch (IOException e) {
            Theme.error(messageLabel, "Could not save data/wallet.txt.");
        }
    }

    private void showWallet() {
        depositLabel.setText(String.format("%,d", wallet.deposit()));
        costLabel.setText(String.format("%,d", wallet.totalCost()));
        cashLabel.setText(String.format("%,d", wallet.cash()));
        cashLabel.setForeground(wallet.cash() < 0 ? Theme.RED : Theme.GREEN);

        bars.forEach((category, bar) -> bar.show(wallet.cost(category), wallet.totalCost()));
    }
}
