import javax.swing.SwingUtilities;

import ui.Theme;
import ui.WalletWindow;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Theme.install();
            new WalletWindow();
        });
    }
}
