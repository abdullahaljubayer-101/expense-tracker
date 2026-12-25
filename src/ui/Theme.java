package ui;

import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;

// Colors, fonts and ready-made components, so the whole window has one style.
public class Theme {

    static final Color BACKGROUND = new Color(0xF3F5F8);
    static final Color SURFACE = Color.WHITE;
    static final Color LINE = new Color(0xD5DBE3);
    static final Color TEXT = new Color(0x1C2530);
    static final Color MUTED = new Color(0x5A6675);
    static final Color BLUE = new Color(0x2B5CA8);
    static final Color GREEN = new Color(0x1D7A56);
    static final Color RED = new Color(0xB3372B);
    static final Color SELECTED = new Color(0xE0E9F7);

    public static void install() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException e) {
            System.err.println("Using the default look: " + e.getMessage());
        }

        Font font = new Font(Font.SANS_SERIF, Font.PLAIN, 14);

        for (Object key : UIManager.getLookAndFeelDefaults().keySet().toArray())
            if (key.toString().endsWith(".font"))
                UIManager.put(key, new FontUIResource(font));

        UIManager.put("Panel.background", SURFACE);
        UIManager.put("ComboBox.background", SURFACE);
        UIManager.put("ComboBox.foreground", TEXT);
        UIManager.put("ComboBox.selectionBackground", SELECTED);
        UIManager.put("ComboBox.selectionForeground", TEXT);
    }

    static JFrame window(String title, JComponent content, int width, int height) {
        JFrame frame = new JFrame(title);

        content.setBackground(BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(24, 24, 20, 24));

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(content);
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(width, height));
        frame.setLocationRelativeTo(null);

        return frame;
    }

    static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 22f));
        label.setForeground(TEXT);
        return label;
    }

    static JLabel hint(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(MUTED);
        return label;
    }

    // Shows the result of the last action in green or red.
    static JLabel message() {
        JLabel label = new JLabel(" ");
        label.setBorder(BorderFactory.createEmptyBorder(14, 0, 0, 0));
        return label;
    }

    static void success(JLabel label, String text) {
        label.setForeground(GREEN);
        label.setText(text);
    }

    static void error(JLabel label, String text) {
        label.setForeground(RED);
        label.setText(text);
    }

    // A white box with a heading and its fields stacked below it.
    static JPanel card(String heading, JComponent... rows) {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE), BorderFactory.createEmptyBorder(16, 18, 18, 18)));

        GridBagConstraints position = new GridBagConstraints();
        position.gridx = 0;
        position.weightx = 1;
        position.fill = GridBagConstraints.HORIZONTAL;
        position.insets = new Insets(0, 0, 12, 0);

        if (heading != null) {
            JLabel label = new JLabel(heading);
            label.setFont(label.getFont().deriveFont(Font.BOLD, 15f));
            label.setForeground(TEXT);
            card.add(label, position);
        }

        for (int i = 0; i < rows.length; i++) {
            if (i == rows.length - 1)
                position.insets = new Insets(2, 0, 0, 0);

            card.add(rows[i], position);
        }

        // Pushes everything to the top.
        position.weighty = 1;
        card.add(Box.createGlue(), position);

        return card;
    }

    static JPanel field(String name, JComponent input) {
        JLabel label = new JLabel(name);
        label.setForeground(MUTED);
        label.setLabelFor(input);

        Border border = BorderFactory.createLineBorder(LINE);

        if (input instanceof JTextField)
            border = BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(0, 8, 0, 8));

        if (input instanceof JComboBox<?> comboBox)
            styleComboBox(comboBox);

        input.setBorder(border);
        input.setBackground(SURFACE);
        input.setForeground(TEXT);
        input.setPreferredSize(new Dimension(190, 34));

        JPanel field = new JPanel(new BorderLayout(0, 4));
        field.setOpaque(false);
        field.add(label, BorderLayout.NORTH);
        field.add(input, BorderLayout.CENTER);

        return field;
    }

    private static void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new BasicArrowButton(SwingConstants.SOUTH, SURFACE, SURFACE, TEXT, SURFACE);
                arrow.setBorder(BorderFactory.createEmptyBorder());
                return arrow;
            }
        });

        ((JLabel) comboBox.getRenderer()).setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
    }

    static JButton primaryButton(String text, ActionListener onClick) {
        return button(text, BLUE, Color.WHITE, onClick);
    }

    static JButton dangerButton(String text, ActionListener onClick) {
        return button(text, SURFACE, RED, onClick);
    }

    private static JButton button(String text, Color background, Color textColor, ActionListener onClick) {
        JButton button = new JButton(text);
        Color line = background.equals(SURFACE) ? LINE : background;

        button.setFont(button.getFont().deriveFont(Font.BOLD));
        button.setBackground(background);
        button.setForeground(textColor);
        button.setUI(new BasicButtonUI());
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(line), BorderFactory.createEmptyBorder(8, 18, 8, 18)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(onClick);

        // Shows which button is selected when using the keyboard.
        button.addChangeListener(e -> button.setBackground(
                button.getModel().isRollover() || button.isFocusOwner() ? shade(background) : background));

        return button;
    }

    private static Color shade(Color color) {
        return new Color(color.getRed() * 92 / 100, color.getGreen() * 92 / 100, color.getBlue() * 92 / 100);
    }
}
