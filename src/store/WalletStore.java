package store;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import model.Category;
import model.Wallet;

// Saves the wallet in a text file, one "name: amount" on each line.
public class WalletStore {

    private static final Path FILE = Path.of("data", "wallet.txt");
    private static final String DEPOSIT = "Deposit";

    public Wallet load() throws IOException {
        Wallet wallet = new Wallet();

        if (!Files.exists(FILE))
            return wallet;

        for (String line : Files.readAllLines(FILE)) {
            String[] parts = line.split(":");

            if (line.isBlank())
                continue;

            try {
                add(wallet, parts[0].strip(), Long.parseLong(parts[1].strip()));
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                throw new IOException("Can not understand this line: " + line, e);
            }
        }

        return wallet;
    }

    private void add(Wallet wallet, String name, long amount) {
        if (name.equals(DEPOSIT))
            wallet.addDeposit(amount);
        else
            wallet.addCost(Category.valueOf(name.toUpperCase()), amount);
    }

    public void save(Wallet wallet) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(DEPOSIT + ": " + wallet.deposit());

        for (Category category : Category.values())
            lines.add(category + ": " + wallet.cost(category));

        Files.createDirectories(FILE.getParent());
        Files.write(FILE, lines);
    }
}
