package ui;

import java.awt.*;

import javax.swing.*;

// One row of the cost list: the category, its amount and a bar for its share.
class CategoryBar extends JPanel {

    private static final int BAR_HEIGHT = 8;

    private final JLabel amountLabel = new JLabel();
    private double share;

    CategoryBar(String name) {
        super(new BorderLayout());

        JLabel nameLabel = new JLabel(name);
        nameLabel.setForeground(Theme.TEXT);
        amountLabel.setForeground(Theme.TEXT);

        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(0, 0, BAR_HEIGHT + 8, 0));
        add(nameLabel, BorderLayout.WEST);
        add(amountLabel, BorderLayout.EAST);
    }

    void show(long cost, long totalCost) {
        share = totalCost == 0 ? 0 : (double) cost / totalCost;
        amountLabel.setText(String.format("%,d  (%.0f%%)", cost, share * 100));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        int top = getHeight() - BAR_HEIGHT;

        graphics.setColor(Theme.SELECTED);
        graphics.fillRect(0, top, getWidth(), BAR_HEIGHT);
        graphics.setColor(Theme.BLUE);
        graphics.fillRect(0, top, (int) Math.round(getWidth() * share), BAR_HEIGHT);
    }
}
